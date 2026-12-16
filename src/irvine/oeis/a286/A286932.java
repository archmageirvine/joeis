package irvine.oeis.a286;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A286932 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of continued fraction 1/(1 + k*x/(1 + k*x^2/(1 + k*x^3/(1 + k*x^4/(1 + k*x^5/(1 + ...)))))).
 * @author Gregory Morse
 */
public class A286932 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A286932() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(-k), Z::valueOf)));
  }
}
