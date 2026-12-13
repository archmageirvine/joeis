package irvine.oeis.a163;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163918 Inverse permutation to A163917.
 * @author Gregory Morse
 */
public class A163918 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163918() {
    super(0, DirectSequence.create(new A163358()), new A163906());
  }
}
