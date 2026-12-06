package irvine.oeis.a212;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A212581 Number of equivalence classes of S_n under transformations of positionally and numerically adjacent elements of the form abc &lt;--&gt; acb &lt;--&gt; bac where a&lt;b&lt;c.
 * @author Sean A. Irvine
 */
public class A212581 extends GfSequence {

  /** Construct the sequence. */
  public A212581() {
    super(0, Series.createSum("k!*(x*(1-x^2)^2/(1-x^3))^k", 0));
  }
}

