package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291652 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of k-th power of continued fraction 1/(1 - x/(1 - x^2/(1 - x^3/(1 - x^4/(1 - x^5/(1 - ...)))))).
 * @author Gregory Morse
 */
public class A291652 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291652() {
    super(0, k -> RING.pow(Series.create(new MonomialContinuedFraction(j -> Z.ONE, Z::valueOf)), k));
  }
}
