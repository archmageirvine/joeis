package irvine.oeis.a286;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A286509 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of k-th power of continued fraction 1/(1 + x/(1 + x^2/(1 + x^3/(1 + x^4/(1 + x^5/(1 + ...)))))).
 * @author Gregory Morse
 */
public class A286509 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A286509() {
    super(0, k -> RING.pow(Series.create(new MonomialContinuedFraction(j -> Z.NEG_ONE, Z::valueOf)), k));
  }
}
