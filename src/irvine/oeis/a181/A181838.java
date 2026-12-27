package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.base.StrongCoprimeStatistics;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A181838 T(n,p) = [p prime and is strongly prime to n], the indicator function of strongly coprime primes, triangle read by rows.
 * @author Gregory Morse
 */
public class A181838 extends LambdaTriangle {

  /** Construct the sequence. */
  public A181838() {
    super(0, (n, k) -> StrongCoprimeStatistics.isStrongCoprime(n, k) && Z.valueOf(k).isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
