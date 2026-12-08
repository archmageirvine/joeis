package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381116 Indices of composite terms in A381019.
 * @author Gregory Morse
 */
public class A381116 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381116() {
    super(1, 1, new A381019(), COMPOSITE);
  }
}
