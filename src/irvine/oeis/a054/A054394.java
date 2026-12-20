package irvine.oeis.a054;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001006;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A054394 Number of permutations with certain forbidden subsequences.
 * @author Sean A. Irvine
 */
public class A054394 extends IntegerGfSequence implements Conjectural {

  /** Construct the sequence. */
  public A054394() {
    super(0, SQ.add(SQ.one(), SQ.substitute(SeriesParser.parse("(x-2*x^2+x^3-x^4)/(1-3*x+3*x^2-3*x^3+2*x^4-x^5)"), SQ.shift(Series.create((Sequence) new A001006()), 1))));
  }
}
