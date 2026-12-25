package irvine.oeis.a257;

import irvine.oeis.PartialSumSequence;

/**
 * A257805 Partial sums of A257259: a(0) = 1; for n &gt;= 1, a(n) = A257259(n) + a(n-1).
 * @author Gregory Morse
 */
public class A257805 extends PartialSumSequence {
  /** Construct the sequence. */
  public A257805() {
    super(0, new A257259());
  }
}
