package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A348742 Odd numbers k for which A161942(k) &gt;= k, where A161942 is the odd part of sigma.
 * @author Gregory Morse
 */
public class A348742 extends FilterSequence {

  /** Construct the sequence. */
  public A348742() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      new Q(Functions.SIGMA.z(1, n)).divide(new Q(Z.valueOf(2))
        .pow(Functions.VALUATION.z(Functions.SIGMA.z(1, n), Z.valueOf(2)).longValueExact()))
        .compareTo(new Q(n)) >= 0);
  }
}
