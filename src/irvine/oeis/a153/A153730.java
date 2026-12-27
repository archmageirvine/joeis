package irvine.oeis.a153;

import irvine.oeis.PartialSumSequence;

/**
 * A153730 a(n) = Sum_{m=1..n} A153452(m).
 * @author Gregory Morse
 */
public class A153730 extends PartialSumSequence {

  /** Construct the sequence. */
  public A153730() {
    super(1, new A153452());
  }
}
