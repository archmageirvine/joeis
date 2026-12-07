package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.InducedBinaryWordSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344961 a(n) is the number of runs in the n-th word in A341258.
 * @author Gregory Morse
 */
public class A344961 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344961() {
    super(1, A341258.words(), InducedBinaryWordSequence::runs);
  }
}
