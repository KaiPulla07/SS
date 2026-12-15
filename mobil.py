import pandas as pd
import numpy as np
from sklearn.cluster import KMeans
from sklearn.preprocessing import StandardScaler
np.random.seed(42)
n_users = 200
df = pd.DataFrame({
    'User_ID': [f"User_{i+1}" for i in range(n_users)],
    'Daily_Sessions': np.concatenate([np.random.randint(1, 5, 80), np.random.randint(6, 15, 80), np.random.randint(16, 40, 40)]),
    'Avg_Duration_Minutes': np.concatenate([np.random.uniform(5, 20, 80), np.random.uniform(25, 70, 80), np.random.uniform(80, 200, 40)]),
    'Screen_Actions': np.concatenate([np.random.randint(5, 30, 80), np.random.randint(40, 120, 80), np.random.randint(150, 400, 40)])
})
features = ['Daily_Sessions', 'Avg_Duration_Minutes', 'Screen_Actions']
scaler = StandardScaler()
X_scaled = scaler.fit_transform(df[features])
kmeans = KMeans(n_clusters=3, random_state=42, n_init=10)
df['Cluster'] = kmeans.fit_predict(X_scaled)
profiles = df.groupby('Cluster')[features].mean().round(2)
profiles['User_Count'] = df['Cluster'].value_counts()
print(profiles)
