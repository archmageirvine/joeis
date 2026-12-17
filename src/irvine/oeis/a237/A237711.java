package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A237711 The number of P-positions in the game of Nim with up to four piles, allowing for piles of zero, such that the total number of objects in all piles is 2n.
 * @author Sean A. Irvine
 */
public class A237711 extends GfSequence {

  /** Construct the sequence. */
  public A237711() {
    super(0, Series.createProduct("1 + 6*x^(2^k) + x^(2^(k+1))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)));
  }
}
