package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;

/**
 * A376254 Numbers k such that A376294(k) &lt; k.
 * @author Gregory Morse
 */
public class A376254 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376254() {
    super(1, 1, new A376294(), (n, k) -> k.compareTo(n.longValue()) < 0);
  }
}
