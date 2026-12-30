package irvine.oeis.a262;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A262435 Fixed points of permutations A262411 and A262429.
 * @author Gregory Morse
 */
public class A262435 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A262435() {
    super(1, new A262411());
  }
}
