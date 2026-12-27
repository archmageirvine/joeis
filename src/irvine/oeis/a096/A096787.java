package irvine.oeis.a096;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A096787 Primes of form 4n+3 that are the sum of two consecutive composite numbers.
 * @author Gregory Morse
 */
public class A096787 extends FilterSequence {

  /** Construct the sequence. */
  public A096787() {
    super(1, new FixedWindowSums(new A002808(), 2), k -> k.mod(4) == 3 && k.isProbablePrime());
  }
}
