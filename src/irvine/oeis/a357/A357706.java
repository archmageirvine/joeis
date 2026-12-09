package irvine.oeis.a357;

import irvine.oeis.CompositionWordFilter;

/**
 * A357706 Numbers k such that the k-th composition in standard order has half-alternating sum and skew-alternating sum both 0.
 * @author Gregory Morse
 */
public class A357706 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A357706() {
    super(1, p -> signedSum(p, 0b0011, false) == 0 && signedSum(p, 0b1001, false) == 0);
  }
}
