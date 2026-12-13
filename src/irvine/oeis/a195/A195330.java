package irvine.oeis.a195;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a080.A080670;

/**
 * A195330 Numbers n such that A080670(n) &lt; n.
 * @author Gregory Morse
 */
public class A195330 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A195330() {
    super(1, 1, new A080670(), (n, k) -> k.compareTo(n.longValue()) < 0);
  }
}
