package irvine.oeis.a336;

import irvine.oeis.LambdaSequence;

/**
 * A336570 Number of maximal sets of proper divisors d|n, d &lt; n, all belonging to A130091 (numbers with distinct prime multiplicities) and forming a divisibility chain.
 * @author Gregory Morse
 */
public class A336570 extends LambdaSequence {

  /** Construct the sequence. */
  public A336570() {
    super(1, n -> A336571.count(n, true));
  }
}
