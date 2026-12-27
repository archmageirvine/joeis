package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305983 Filter sequence combining from all proper divisors d of n, the prime signature of 2d+1.
 * @author Gregory Morse
 */
public class A305983 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305983() {
    super(1, new A305982());
  }
}
