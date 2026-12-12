package irvine.oeis.a232;

import irvine.math.zi.GaussianLatticePoints;
import irvine.oeis.LambdaSequence;

/**
 * A232705 Number of Gaussian integers z satisfying (n-1)/2 &lt; |z| &lt; n/2.
 * @author Gregory Morse
 */
public class A232705 extends LambdaSequence {

  /** Construct the sequence. */
  public A232705() {
    super(1, n -> GaussianLatticePoints.inDisk((n * n - 1) / 4).subtract(GaussianLatticePoints.inDisk((n - 1) * (n - 1) / 4)));
  }
}
