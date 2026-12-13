package irvine.oeis.a120;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a119.A119999;

/**
 * A120003 Partial sums of A119999.
 * @author Gregory Morse
 */
public class A120003 extends PartialSumSequence {

  /** Construct the sequence. */
  public A120003() {
    super(0, new A119999());
  }
}
