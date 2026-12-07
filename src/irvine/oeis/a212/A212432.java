package irvine.oeis.a212;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A212432 Number of equivalence classes of S_n under transformations of positionally and numerically adjacent elements of the form abc &lt;--&gt; acb &lt;--&gt; cba where a&lt;b&lt;c.
 * @author Sean A. Irvine
 */
public class A212432 extends GfSequence {

  /** Construct the sequence. */
  public A212432() {
    super(0, Series.createSum("k!*(x*(1-2*x^2))^k", 0));
  }
}

