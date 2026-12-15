package irvine.oeis.a151;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A151685 a(n) = Sum_{k &gt;= 0} bin2(wt(n+k),k+1), where bin2(i,j) = A013609(i,j), wt(i) = A000120(i).
 * @author Sean A. Irvine
 */
public class A151685 extends GfSequence {

  /** Construct the sequence. */
  public A151685() {
    super(0, Series.createProduct("(1 + 2*x^(2^k-1) + x^(2^k))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)));
  }
}
