package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.InducedBinaryWordSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344165 a(n) = number of runs in n-th word in A342910.
 * @author Gregory Morse
 */
public class A344165 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344165() {
    super(1, A342910.words(), InducedBinaryWordSequence::runs);
  }
}
