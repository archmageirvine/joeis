package irvine.oeis.a099;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A099385 Number of partitions of 2*n into minimal numbers.
 * @author Gregory Morse
 */
public class A099385 extends AffineSubsequence {
  /** Construct the sequence. */
  public A099385() {
    super(0, new A099383(), 2, 0);
  }
}
