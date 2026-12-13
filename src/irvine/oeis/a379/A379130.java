package irvine.oeis.a379;

import irvine.oeis.LambdaSequence;

/**
 * A379130 a(n) is the number of unitary divisors d of n for which A048720(A065621(sigma(d)),sigma(n/d)) is equal to sigma(n).
 * @author Gregory Morse
 */
public class A379130 extends LambdaSequence {

  /** Construct the sequence. */
  public A379130() {
    super(1, n -> A379113.count(n, false));
  }
}
