package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A253317 Indices in A261283 where records occur.
 * @author Sean A. Irvine
 */
public class A253317 extends GfSequence {

  /** Construct the sequence. */
  public A253317() {
    super(1, SQ.divide(SQ.shift(Series.createSum("(2^((2^k)-1))*x^(2^k)/(1+x^(2^k))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)), 1), SQ.oneMinusXToTheN(1)));
  }
}

