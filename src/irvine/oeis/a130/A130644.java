package irvine.oeis.a130;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A130644 Number of degree-2n permutations without odd cycles and such that number of cycles of size 2k is odd (or zero) for every k.
 * @author Sean A. Irvine
 */
public class A130644 extends EgfSequence {

  /** Construct the sequence. */
  public A130644() {
    super(0, 2, Series.createProduct("1+sinh(x^(2*k)/(2*k))", 1));
  }
}
