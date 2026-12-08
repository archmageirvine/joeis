package irvine.oeis.a373;

import irvine.oeis.FilterPositionSequence;

/**
 * A373787 Indices of even terms in A373390.
 * @author Gregory Morse
 */
public class A373787 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A373787() {
    super(1, 1, new A373390(), EVEN);
  }
}
