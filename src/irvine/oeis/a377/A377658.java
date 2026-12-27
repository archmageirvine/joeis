package irvine.oeis.a377;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A377658 a(n) = Sum_{k=0 .. n} Sum_{j=0 .. k} tan(j*Pi/(1 + 2*k))^(2*(n - k)). Antidiagonal sums of A377657.
 * @author Gregory Morse
 */
public class A377658 extends RowSumSequence {

  /** Construct the sequence. */
  public A377658() {
    super(0, new A377657());
  }
}
