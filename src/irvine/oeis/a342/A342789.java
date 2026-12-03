package irvine.oeis.a342;

import irvine.oeis.base.InducedBinaryWordSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342789 a(n) = runlength of n-th word in A342753.
 * @author Gregory Morse
 */
public class A342789 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342789() {
    super(1, A342753.words(), InducedBinaryWordSequence::runs);
  }
}
