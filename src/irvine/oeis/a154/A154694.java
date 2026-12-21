package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A154694 Triangle read by rows: T(n,k) = ((3/2)^k*2^n + (2/3)^k*3^n)*A008292(n+1,k+1).
 * @author Gregory Morse
 */
public class A154694 extends LambdaTriangle {

  /** Construct the sequence. */
  public A154694() {
    super(0, (n, k) -> {
      final Z factor = Z.THREE.pow(k).shiftLeft(n - k).add(Z.THREE.pow(n - k).shiftLeft(k));
      return Functions.EULERIAN1.z(n + 1, k).multiply(factor);
    });
  }
}
