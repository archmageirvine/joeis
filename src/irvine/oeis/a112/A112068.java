package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112068 Positive integers i for which A112049(i) == 8.
 * @author Gregory Morse
 */
public class A112068 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112068() {
    super(1, 1, new A112049(), 8);
  }
}
