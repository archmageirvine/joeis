package irvine.oeis.a239;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a238.A238862;

/**
 * A239943 Fixed points of the permutations A239965 and A238862.
 * @author Gregory Morse
 */
public class A239943 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A239943() {
    super(1, new A238862());
  }
}
