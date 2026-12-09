package irvine.oeis.a357;

import irvine.oeis.CompositionWordFilter;

/**
 * A357625 Numbers k such that the k-th composition in standard order has half-alternating sum 0.
 * @author Gregory Morse
 */
public class A357625 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A357625() {
    super(1, p -> signedSum(p, 0b0011, false) == 0);
  }
}
