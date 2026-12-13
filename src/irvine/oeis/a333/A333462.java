package irvine.oeis.a333;

import irvine.math.zi.GaussianLatticePoints;
import irvine.oeis.LambdaSequence;

/**
 * A333462 a(n) is the number of Gaussian integers z such that (n-1)/2 &lt; |z| &lt;= n/2, divided by 4.
 * @author Gregory Morse
 */
public class A333462 extends LambdaSequence {

  /** Construct the sequence. */
  public A333462() {
    super(1, n -> GaussianLatticePoints.inDisk(n * n / 4).subtract(GaussianLatticePoints.inDisk((n - 1) * (n - 1) / 4)).divide(4));
  }
}
