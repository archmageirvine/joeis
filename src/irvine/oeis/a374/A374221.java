package irvine.oeis.a374;

import irvine.oeis.FilterPositionSequence;

/**
 * A374221 Indices of 1's in A374200, where A374200 is the minimum value of A347381 that it obtains among unitary divisors of n larger than 1.
 * divisors of n larger than 1.
 * @author Gregory Morse
 */
public class A374221 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A374221() {
    super(1, 1, new A374200(), 1);
  }
}
