package irvine.oeis.a163;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163908 Inverse permutation to A163907.
 * @author Gregory Morse
 */
public class A163908 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163908() {
    super(0, DirectSequence.create(new A163358()), new A163356());
  }
}
