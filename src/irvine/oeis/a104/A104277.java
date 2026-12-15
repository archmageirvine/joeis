package irvine.oeis.a104;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A104277 Number of partitions of n in which both even and odd squares occur with multiplicity 1. There is no restriction on the parts which are twice odd squares.
 * @author Sean A. Irvine
 */
public class A104277 extends GfSequence {

  /** Construct the sequence. */
  public A104277() {
    super(0, Series.createProduct("(1+x^((2*k)^2))/(1-x^((2*k-1)^2))", 1));
  }
}
