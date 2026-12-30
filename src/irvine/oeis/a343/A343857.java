package irvine.oeis.a343;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A343857 Partial sums of A343856.
 * @author Gregory Morse
 */
public class A343857 extends PrependSequence {

  /** Construct the sequence. */
  public A343857() {
    super(0, new PartialSumSequence(new A343856()), 0);
  }
}
