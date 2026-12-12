package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A383064 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where column k is the expansion of e.g.f. Sum_{j&gt;=0} (j+1)^k * (-log(1-x))^j / j!.
 * @author Gregory Morse
 */
public class A383064 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A383064() {
    super(0, 0, 0,
      k -> SQ.substitute(series(n -> new Q(Z.valueOf(n + 1).pow(k), Functions.FACTORIAL.z(n))), SeriesParser.parse("-log(1-x)")));
  }
}
