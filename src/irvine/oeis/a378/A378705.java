package irvine.oeis.a378;

import irvine.oeis.DirectSequence;
import irvine.oeis.a379.A379342;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A378705 Inverse permutation to A378200.
 * @author Gregory Morse
 */
public class A378705 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A378705() {
    super(1, DirectSequence.create(new A379342()), new A378200());
  }
}
