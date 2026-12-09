package irvine.oeis.a277;

import irvine.oeis.FilterPositionSequence;

/**
 * A277009 Numbers not in range of A277012: numbers such that at least one run of 1-bits in their binary expansion is longer than 1 + the total number of 0-bits anywhere right of that run.
 * @author Gregory Morse
 */
public class A277009 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277009() {
    super(0, new A277007(), k -> k.signum() > 0);
  }
}
