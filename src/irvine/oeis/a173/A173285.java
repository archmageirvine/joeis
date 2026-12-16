package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A173285 A(x) satisfies: Fibonacci(x)/x = A(x)/A(x^2).
 * @author Sean A. Irvine
 */
public class A173285 extends GfSequence {

  /** Construct the sequence. */
  public A173285() {
    super(0, Series.createProduct("1/(1 - x^(2^k) - x^(2^(k + 1)))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)));
  }
}
