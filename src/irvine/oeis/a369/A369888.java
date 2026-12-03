package irvine.oeis.a369;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A369888 Sum of products of cubes of parts , counted without multiplicity, in all partitions of n.
 * @author Sean A. Irvine
 */
public class A369888 extends GfSequence {

  /** Construct the sequence. */
  public A369888() {
    super(0, Series.createProduct("1 + (k^3)*x^k/(1-x^k)", 1));
  }
}

