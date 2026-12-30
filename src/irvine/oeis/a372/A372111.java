package irvine.oeis.a372;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a124.A124652;

/**
 * A372111 Partial sums of A124652.
 * @author Gregory Morse
 */
public class A372111 extends PartialSumSequence {

  /** Construct the sequence. */
  public A372111() {
    super(1, new A124652());
  }
}
