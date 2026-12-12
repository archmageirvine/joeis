package irvine.oeis.a245;

import irvine.oeis.FilterPositionSequence;

/**
 * A245213 Numbers n such that A245212(n) &lt; n.
 * @author Gregory Morse
 */
public class A245213 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A245213() {
    super(1, 1, new A245212(), (n, k) -> k.compareTo(n.longValue()) < 0);
  }
}
