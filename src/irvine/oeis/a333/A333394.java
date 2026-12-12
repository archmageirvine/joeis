package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333394 Total length of all longest runs of 0's in solus bitstrings of length n.
 * @author Sean A. Irvine
 */
public class A333394 extends GfSequence {

  /** Construct the sequence. */
  public A333394() {
    super(0, Series.createSum("(1+x)/(1-x-x^2)-(1+x-x^k-x^(k+1))/(1-x-x^2+x^(k+1))", 1));
  }
}
