package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.InducedBinaryWordSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342749 a(n) = number of runs in n-th word in A341334.
 * @author Gregory Morse
 */
public class A342749 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342749() {
    super(1, A341334.words(), InducedBinaryWordSequence::runs);
  }
}
