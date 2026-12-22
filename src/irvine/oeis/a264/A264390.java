package irvine.oeis.a264;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a267.A267326;

/**
 * A264390 Partial sums of A267326.
 * @author Gregory Morse
 */
public class A264390 extends PartialSumSequence {

  /** Construct the sequence. */
  public A264390() {
    super(1, new A267326().skip());
  }
}
