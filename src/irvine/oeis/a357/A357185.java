package irvine.oeis.a357;

import irvine.oeis.CompositionWordFilter;

/**
 * A357185 Numbers k such that the k-th composition in standard order has the same length as the absolute value of its alternating sum.
 * @author Gregory Morse
 */
public class A357185 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A357185() {
    super(1, p -> p.length == Math.abs(signedSum(p, 0b0101, false)));
  }
}
