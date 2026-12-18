package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A304002 Number of partitions of n into at most 1 copy of 2^3, 2 copies of 3^3, 3 copies of 4^3, ... .
 * @author Sean A. Irvine
 */
public class A304002 extends GfSequence {

  /** Construct the sequence. */
  public A304002() {
    super(0, Series.createProduct("(1-x^(k^4))/(1-x^(k^3))", 2, Functions.CBRT::l));
  }
}
