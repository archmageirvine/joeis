package irvine.oeis.a359;

import irvine.oeis.FilterPositionSequence;

/**
 * A359267 Numbers k such that A359194(k) &lt; k.
 * @author Gregory Morse
 */
public class A359267 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359267() {
    super(1, 0, new A359194(), (n, k) -> k.compareTo(n.longValue()) < 0);
  }
}
