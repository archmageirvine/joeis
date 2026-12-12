package irvine.oeis.a354;

import irvine.oeis.a068.A068228;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;

/**
 * A354467 Positive integers whose prime factors are congruent to 1 (mod 12).
 * @author Gregory Morse
 */
public class A354467 extends PrimeMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A354467() {
    super(1, new A068228());
  }
}
