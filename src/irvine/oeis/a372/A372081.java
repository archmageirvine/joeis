package irvine.oeis.a372;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a373.A373390;

/**
 * A372081 Indices of odd nonprime terms in A373390.
 * @author Gregory Morse
 */
public class A372081 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372081() {
    super(1, 1, new A373390(), ODD.and(NONPRIME));
  }
}
