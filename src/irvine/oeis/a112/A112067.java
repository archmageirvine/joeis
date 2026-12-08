package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112067 Positive integers i for which A112049(i) == 7.
 * @author Gregory Morse
 */
public class A112067 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112067() {
    super(1, 1, new A112049(), 7);
  }
}
