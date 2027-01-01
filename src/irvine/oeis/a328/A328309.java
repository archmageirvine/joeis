package irvine.oeis.a328;

import irvine.oeis.PartialSumSequence;

/**
 * A328309 a(n) counts the numbers in 0..n whose k-th arithmetic derivative is zero for some k &gt;= 0.
 * @author Gregory Morse
 */
public class A328309 extends PartialSumSequence {

  /** Construct the sequence. */
  public A328309() {
    super(0, new A328308());
  }
}
