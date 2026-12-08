package irvine.oeis.a162;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a160.A160120;

/**
 * A162778 Partial sums of A160120.
 * @author Gregory Morse
 */
public class A162778 extends PartialSumSequence {

  /** Construct the sequence. */
  public A162778() {
    super(new A160120());
  }
}
