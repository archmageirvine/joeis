package irvine.oeis.a114;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A114902 Number of compositions of {1,..,n} such that no two adjacent parts are of equal size (labeled Carlitz compositions).
 * @author Sean A. Irvine
 */
public class A114902 extends EgfSequence {

  /** Construct the sequence. */
  public A114902() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("x^k/(k! + x^k)", 1))));
  }
}
