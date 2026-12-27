package irvine.oeis.a398;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A398481 a(n) = Sum_{k=0..n} n^n * exp(1/n) * Gamma(n - k + 1, 1/n) for n &gt;= 1, a(0) = 1. Row sums of A398480.
 * @author Gregory Morse
 */
public class A398481 extends RowSumSequence {

  /** Construct the sequence. */
  public A398481() {
    super(0, new A398480());
  }
}
