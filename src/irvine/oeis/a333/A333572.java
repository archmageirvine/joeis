package irvine.oeis.a333;

import irvine.math.zi.GaussianLatticePoints;
import irvine.oeis.LambdaSequence;

/**
 * A333572 a(n) is the number of Gaussian integers z with 0 &lt; |z| &lt;= n/2.
 * @author Gregory Morse
 */
public class A333572 extends LambdaSequence {

  /** Construct the sequence. */
  public A333572() {
    super(1, n -> GaussianLatticePoints.inDisk(n * n / 4).subtract(1));
  }
}
