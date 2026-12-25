package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352342 Lazy-Pell-Niven numbers: numbers that are divisible by the sum of the digits in their maximal (or lazy) representation in terms of the Pell numbers (A352339).
 * @author Gregory Morse
 */
public class A352342 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352342() {
    super(Type.LAZY_PELL, 1);
  }
}
