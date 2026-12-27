package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.base.StrongCoprimeStatistics;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A181837 T(n,k) = [k is strongly prime to n], the indicator function of strong coprimality, triangle read by rows.
 * @author Gregory Morse
 */
public class A181837 extends LambdaTriangle {

  /** Construct the sequence. */
  public A181837() {
    super(0, (n, k) -> StrongCoprimeStatistics.isStrongCoprime(n, k) ? Z.ONE : Z.ZERO);
  }
}
