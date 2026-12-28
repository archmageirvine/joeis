package irvine.oeis.a300;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A300833 Filter sequence combining A300830(n), A300831(n) and A300832(n), three products formed from such proper divisors d of n for which mu(n/d) = 0, +1 or -1 respectively, where mu is M\u00f6bius mu function (A008683).
 * @author Gregory Morse
 */
public class A300833 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A300833() {
    super(1, new A300830(), new A300831(), new A300832());
  }
}
