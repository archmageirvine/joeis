package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A294199 Number of partitions of n into powers of 2 such that 1 and 2 cannot both be parts of a particular partition, and 4 and 8 cannot both be parts of a particular partition, and 16 and 32, and so on.
 * @author Sean A. Irvine
 */
public class A294199 extends GfSequence {

  /** Construct the sequence. */
  public A294199() {
    super(0, Series.createProduct("(1 - x^(3*2^(2*k-2))) / (1 - x^(2^(k-1)))", 1, k -> Functions.DIGIT_LENGTH.l(2, k)));
  }
}
