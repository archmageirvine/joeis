package irvine.oeis.a330;

import irvine.oeis.FilterPositionSequence;

/**
 * A330440 Numbers k such that A316774(k) != A316774(j) for all 0 &lt;= j &lt; k.
 * @author Gregory Morse
 */
public class A330440 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A330440() {
    super(1, 0, new A330439(), 1);
  }
}
