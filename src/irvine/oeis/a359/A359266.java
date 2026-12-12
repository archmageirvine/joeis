package irvine.oeis.a359;

import irvine.oeis.FilterPositionSequence;

/**
 * A359266 Numbers k such that A359194(k) &gt; k.
 * @author Gregory Morse
 */
public class A359266 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359266() {
    super(1, 0, new A359194(), (n, k) -> k.compareTo(n.longValue()) > 0);
  }
}
