package irvine.oeis.a096;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A096785 Primes of form 4k+1 which are the sum of two consecutive composite numbers.
 * @author Gregory Morse
 */
public class A096785 extends FilterSequence {

  /** Construct the sequence. */
  public A096785() {
    super(1, new FixedWindowSums(new A002808(), 2), k -> k.mod(4) == 1 && k.isProbablePrime());
  }
}
