package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112062 Positive integers i for which A112049(i) == 2.
 * @author Gregory Morse
 */
public class A112062 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112062() {
    super(1, 1, new A112049(), 2);
  }
}
