package irvine.oeis.a173;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a084.A084680;

/**
 * A173394 Positions of powers of 2 in A084680.
 * @author Gregory Morse
 */
public class A173394 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A173394() {
    super(1, 1, new A084680(), k -> k.bitCount() == 1);
  }
}
