package irvine.oeis.a382;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a377.A377225;

/**
 * A382014 Partial sums of A377225.
 * @author Gregory Morse
 */
public class A382014 extends PartialSumSequence {

  /** Construct the sequence. */
  public A382014() {
    super(0, new A377225());
  }
}
