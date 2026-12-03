package irvine.oeis.a099;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A099386 Number of partitions of 2*n into distinct minimal numbers.
 * @author Gregory Morse
 */
public class A099386 extends AffineSubsequence {
  /** Construct the sequence. */
  public A099386() {
    super(0, new A099384(), 2, 0);
  }
}
