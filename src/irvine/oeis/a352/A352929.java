package irvine.oeis.a352;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a093.A093714;

/**
 * A352929 Indices of primes in A093714.
 * @author Gregory Morse
 */
public class A352929 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A352929() {
    super(1, 1, new A093714(), FilterSequence.PRIME);
  }
}
