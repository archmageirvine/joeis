package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A131996 Number of partitions of n into distinct powers of 2 or of 3.
 * @author Sean A. Irvine
 */
public class A131996 extends GfSequence {

  /** Construct the sequence. */
  public A131996() {
    super(1, SQ.divide(Series.createProduct("((1+x^(2^k))*(1+x^(3^k)))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)), SQ.onePlusXToTheN(1)));
  }
}
