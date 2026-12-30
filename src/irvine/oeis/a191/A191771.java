package irvine.oeis.a191;

import irvine.oeis.FilterPositionSequence;

/**
 * A191771 Positions of 1 in A191770.
 * @author Gregory Morse
 */
public class A191771 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A191771() {
    super(1, 1, new A191770(), 1);
  }
}
