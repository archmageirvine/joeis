package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112063 Positive integers i for which A112049(i) == 3.
 * @author Gregory Morse
 */
public class A112063 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112063() {
    super(1, 1, new A112049(), 3);
  }
}
