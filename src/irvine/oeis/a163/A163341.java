package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163341 Inverse permutation to A163340.
 * @author Gregory Morse
 */
public class A163341 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163341() {
    super(1, new A163337(), v -> v.add(1));
  }
}
