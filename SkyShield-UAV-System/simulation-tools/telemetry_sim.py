import time
import random

def run_uav_simulator():
    print("--- SkyShield UAV Telemetry Engine ---")
    print("Target: Mission Alpha-2026")
    
    try:
        while True:
            # Simulating physical mechanical properties
            altitude = round(random.uniform(110.0, 155.0), 1)
            motor_temp = round(random.uniform(38.0, 82.0), 1)
            
            # Security payload simulation
            packet = f"[SECURE_DATA] ALT:{altitude} | TEMP:{motor_temp} | SIG:AES_ACTIVE"
            
            print(f"Pushing: {packet}")
            
            if motor_temp > 75.0:
                print("⚠️ ALERT: Thermal Threshold Exceeded (Mechanical Stress)")
            
            time.sleep(1.5)
    except KeyboardInterrupt:
        print("\nSimulator Stopped.")

if __name__ == "__main__":
    run_uav_simulator()