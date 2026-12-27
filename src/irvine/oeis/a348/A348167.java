package irvine.oeis.a348;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003714;

/**
 * A348167 Numbers whose binary representation contains a maximal set of nonconsecutive 1's.
 * @author Gregory Morse
 */
public class A348167 extends FilterSequence {

  /** Construct the sequence. */
  public A348167() {
    super(1, new A003714(), n -> n.or(n.shiftLeft(1)).or(n.shiftRight(1)).bitCount() == n.bitLength() + 1);
  }
}
