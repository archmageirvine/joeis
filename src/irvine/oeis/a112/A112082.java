package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112082 Indices where A112080 is zero.
 * @author Gregory Morse
 */
public class A112082 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112082() {
    super(1, new A112080(), ZERO);
  }
}
