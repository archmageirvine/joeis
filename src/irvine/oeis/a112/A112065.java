package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112065 Positive integers i for which A112049(i) == 5.
 * @author Gregory Morse
 */
public class A112065 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112065() {
    super(1, 1, new A112049(), 5);
  }
}
