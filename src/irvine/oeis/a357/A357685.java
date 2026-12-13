package irvine.oeis.a357;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a293.A293228;

/**
 * A357685 Numbers k such that A293228(k) &gt; k.
 * @author Gregory Morse
 */
public class A357685 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A357685() {
    super(1, 1, new A293228(), (n, k) -> k.compareTo(n.longValue()) > 0);
  }
}
