package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112069 Positive integers i for which A112049(i) == 9.
 * @author Gregory Morse
 */
public class A112069 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112069() {
    super(1, 1, new A112049(), 9);
  }
}
