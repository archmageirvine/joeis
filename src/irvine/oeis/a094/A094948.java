package irvine.oeis.a094;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a005.A005589;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A094948 Number of letters in n^2.
 * @author Gregory Morse
 */
public class A094948 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A094948() {
    super(0, DirectSequence.create(new A005589()), new A000290());
  }
}
