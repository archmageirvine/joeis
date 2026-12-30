package irvine.oeis.a140;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a159.A159780;

/**
 * A140900 A nonnegative integer n is included if the binary representation of n and the digit-reversal (with leading 0's) of the binary representation of n do not have any 1's in the same position.
 * @author Gregory Morse
 */
public class A140900 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A140900() {
    super(1, 0, new A159780(), ZERO);
  }
}
