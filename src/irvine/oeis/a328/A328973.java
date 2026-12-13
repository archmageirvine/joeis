package irvine.oeis.a328;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a053.A053392;

/**
 * A328973 Numbers k such that A053392(k) &gt; k.
 * @author Gregory Morse
 */
public class A328973 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A328973() {
    super(1, 0, new A053392(), (n, k) -> k.compareTo(n.longValue()) > 0);
  }
}
