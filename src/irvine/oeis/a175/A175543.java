package irvine.oeis.a175;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;

/**
 * A175543 Nonnegative integers that, when written in binary, are palindromes with a middle run of 0's.
 * @author Gregory Morse
 */
public class A175543 extends FilterSequence {

  /** Construct the sequence. */
  public A175543() {
    super(1, new A006995(), t -> !t.testBit(t.bitLength() / 2));
  }
}
