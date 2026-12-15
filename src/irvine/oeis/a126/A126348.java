package irvine.oeis.a126;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A126348 Limit of reversed rows of triangle A126347, in which row sums equal Bell numbers (A000110).
 * @author Sean A. Irvine
 */
public class A126348 extends GfSequence {

  /** Construct the sequence. */
  public A126348() {
    super(0, Series.createProduct("1+x^k/(1-x)", 1));
  }
}
