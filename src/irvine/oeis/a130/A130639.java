package irvine.oeis.a130;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A130639 Number of degree-2n permutations without even cycles and such that number of cycles of size 2k-1 is even (or zero) for every k.
 * @author Sean A. Irvine
 */
public class A130639 extends EgfSequence {

  /** Construct the sequence. */
  public A130639() {
    super(0, 2, Series.createProduct("cosh(x^(2*k-1)/(2*k-1))", 1));
  }
}
