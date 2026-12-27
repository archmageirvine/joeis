package irvine.oeis.a400;

import irvine.math.series.Series;
import irvine.oeis.a000.A000598;
import irvine.oeis.gf.GfSequence;

/**
 * A400923 Number of achiral n-carbon alkyl radicals C(n)H(2n+1) ignoring stereoisomers.
 * @author Sean A. Irvine
 */
public class A400923 extends GfSequence {

  /** Construct the sequence. */
  public A400923() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), SQ.shift(SQ.substitute(Series.create(new A000598()), 2), 1))));
  }
}
