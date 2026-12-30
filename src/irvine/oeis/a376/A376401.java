package irvine.oeis.a376;

import irvine.oeis.PartialSumSequence;

/**
 * A376401 a(n) = A276075(A376400(n)); Partial sums of A376400.
 * @author Gregory Morse
 */
public class A376401 extends PartialSumSequence {

  /** Construct the sequence. */
  public A376401() {
    super(0, new A376400().prepend(0));
  }
}
