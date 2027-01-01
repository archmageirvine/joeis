package irvine.oeis.a160;

import irvine.oeis.FilterSequence;
import irvine.oeis.a028.A028832;

/**
 * A160520 a(n) is the number of distinct values in the periodic part of the continued fraction of the square root of n-th nonsquare positive integer.
 * @author Gregory Morse
 */
public class A160520 extends FilterSequence {

  /** Construct the sequence. */
  public A160520() {
    super(1, new A028832(), v -> !v.isZero());
  }
}
