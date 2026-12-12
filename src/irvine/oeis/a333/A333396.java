package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A333396 Total length of all longest runs of 0's in multus bitstrings of length n.
 * @author Sean A. Irvine
 */
public class A333396 extends GfSequence {

  /** Construct the sequence. */
  public A333396() {
    super(1, SQ.shift(Series.createSum("(1+x^2)/(1-2*x+x^2-x^3)-(1+x^2-x^(k-1)+x^k-2*x^(k+1))/(1-2*x+x^2-x^3+x^(k+2))", 1), 1));
  }

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
