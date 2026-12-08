package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112066 Positive integers i for which A112049(i) == 6.
 * @author Gregory Morse
 */
public class A112066 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112066() {
    super(1, 1, new A112049(), 6);
  }
}
