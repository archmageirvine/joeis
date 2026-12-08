package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a381.A381662;
import irvine.oeis.a381.A381968;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382499 Inverse permutation to A381968.
 * @author Gregory Morse
 */
public class A382499 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382499() {
    super(1, DirectSequence.create(new A381662()), new A381968());
  }
}
