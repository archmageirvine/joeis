package irvine.oeis.a195;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a194.A194577;

/**
 * A195133 Partial sums of A194577.
 * @author Gregory Morse
 */
public class A195133 extends PartialSumSequence {

  /** Construct the sequence. */
  public A195133() {
    super(1, new A194577());
  }
}
