package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163364 Inverse permutation to A163363.
 * @author Gregory Morse
 */
public class A163364 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163364() {
    super(1, new A163360(), v -> v.add(1));
  }
}
