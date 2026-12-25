package irvine.oeis.a380;

import irvine.oeis.DirectSequence;
import irvine.oeis.a068.A068361;
import irvine.oeis.a378.A378086;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A380413 Terms appearing twice in A378086 (number of nonsquarefree numbers &lt; prime(n)).
 * @author Gregory Morse
 */
public class A380413 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A380413() {
    super(1, DirectSequence.create(new A378086()), new A068361());
  }
}
