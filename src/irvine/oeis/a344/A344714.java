package irvine.oeis.a344;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a008.A008477;

/**
 * A344714 Numbers k such that A008477(k) &gt; k.
 * @author Gregory Morse
 */
public class A344714 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A344714() {
    super(1, 1, new A008477(), (n, k) -> k.compareTo(n.longValue()) > 0);
  }
}
