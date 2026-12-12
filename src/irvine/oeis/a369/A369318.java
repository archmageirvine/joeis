package irvine.oeis.a369;

import irvine.oeis.FilterPositionSequence;

/**
 * A369318 Numbers k such that A091255(k, k + 1) &lt;&gt; 1.
 * @author Gregory Morse
 */
public class A369318 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A369318() {
    super(1, 1, new A369317(), n -> !n.isOne());
  }
}
