package irvine.oeis.a379;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a377.A377091;

/**
 * A379078 Partial sums of A377091.
 * @author Gregory Morse
 */
public class A379078 extends PartialSumSequence {

  /** Construct the sequence. */
  public A379078() {
    super(0, new A377091());
  }
}
