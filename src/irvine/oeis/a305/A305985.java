package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305985 Filter sequence combining from all divisors d &gt; 1 of n, the prime signature of 2d+1.
 * @author Gregory Morse
 */
public class A305985 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305985() {
    super(1, new A305984());
  }
}
