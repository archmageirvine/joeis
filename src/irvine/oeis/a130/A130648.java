package irvine.oeis.a130;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A130648 Number of degree-n permutations without even cycles and such that number of cycles of size 2k-1 is odd (or zero) for every k.
 * @author Sean A. Irvine
 */
public class A130648 extends EgfSequence {

  /** Construct the sequence. */
  public A130648() {
    super(0, Series.createProduct("1+sinh(x^(2*k-1)/(2*k-1))", 1));
  }
}
