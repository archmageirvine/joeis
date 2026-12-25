package irvine.oeis.a351;

import irvine.oeis.base.LucasNivenRuns;

/**
 * A351714 Lucas-Niven numbers: numbers that are divisible by the number of terms in their minimal (or greedy) representation in terms of the Lucas numbers (A130310).
 * @author Gregory Morse
 */
public class A351714 extends LucasNivenRuns {

  /** Construct the sequence. */
  public A351714() {
    super(false, 1);
  }
}
