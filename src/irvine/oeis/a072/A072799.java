package irvine.oeis.a072;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A072799 Self-inverse permutation of natural numbers: A072798(n-1)+1. (one-based).
 * @author Gregory Morse
 */
public class A072799 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A072799() {
    super(1, new A072798(), k -> k.add(1));
  }
}
