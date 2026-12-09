package irvine.oeis.a357;

import irvine.oeis.CompositionWordFilter;

/**
 * A357184 Numbers k such that the k-th composition in standard order has the same length as its alternating sum.
 * @author Gregory Morse
 */
public class A357184 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A357184() {
    super(1, p -> p.length == signedSum(p, 0b0101, false));
  }
}
