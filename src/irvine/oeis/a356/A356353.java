package irvine.oeis.a356;

import irvine.oeis.FilterPositionSequence;

/**
 * A356353 Numbers k such that A356352(k) &lt;&gt; 1.
 * @author Gregory Morse
 */
public class A356353 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A356353() {
    super(1, 0, new A356352(), n -> !n.isOne());
  }
}
