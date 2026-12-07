package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381095 Indices of prime squares in A381019.
 * @author Gregory Morse
 */
public class A381095 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381095() {
    super(1, 1, new A381019(), k -> k.isSquare() && k.sqrt().isProbablePrime());
  }
}
