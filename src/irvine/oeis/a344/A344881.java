package irvine.oeis.a344;

import irvine.oeis.FilterPositionSequence;

/**
 * A344881 Numbers such that A011772(k) &gt; A011772(d) for all their proper divisors d.
 * @author Gregory Morse
 */
public class A344881 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A344881() {
    super(1, 1, new A344880(), 1);
  }
}
