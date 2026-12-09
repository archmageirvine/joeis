package irvine.oeis.a357;

import irvine.oeis.CompositionWordFilter;

/**
 * A357627 Numbers k such that the k-th composition in standard order has skew-alternating sum 0.
 * @author Gregory Morse
 */
public class A357627 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A357627() {
    super(1, p -> signedSum(p, 0b1001, false) == 0);
  }
}
