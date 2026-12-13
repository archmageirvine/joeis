package irvine.oeis.a379;

import irvine.oeis.LambdaSequence;

/**
 * A379129 a(n) is the number of unitary proper divisors d &gt; 1 of n for which A048720(A065621(sigma(d)),sigma(n/d)) is equal to sigma(n).
 * @author Gregory Morse
 */
public class A379129 extends LambdaSequence {

  /** Construct the sequence. */
  public A379129() {
    super(1, n -> A379113.count(n, true));
  }
}
