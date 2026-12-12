package irvine.oeis.a342;

import irvine.oeis.a016.A016041;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;

/**
 * A342572 Positive numbers all of whose prime factors are binary palindromes.
 * @author Gregory Morse
 */
public class A342572 extends PrimeMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A342572() {
    super(1, new A016041());
  }
}
