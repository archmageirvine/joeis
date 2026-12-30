package irvine.oeis.a353;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a208.A208981;

/**
 * A353265 Partial sums of A208981.
 * @author Gregory Morse
 */
public class A353265 extends PartialSumSequence {

  /** Construct the sequence. */
  public A353265() {
    super(1, new A208981());
  }
}
