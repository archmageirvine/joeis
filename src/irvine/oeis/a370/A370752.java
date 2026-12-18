package irvine.oeis.a370;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370752 a(n) = 3^n * [x^n] Product_{k&gt;=1} ((1 + 3*x^k)/(1 - 3*x^k))^(1/3).
 * @author Sean A. Irvine
 */
public class A370752 extends GfSequence {

  /** Construct the sequence. */
  public A370752() {
    super(0, SQ.powE(Series.createProduct("((1 + 3*(3*x)^k)/(1 - 3*(3*x)^k))", 1), Q.ONE_THIRD));
  }
}
