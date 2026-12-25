package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A285313 Number of pairs (a,b) such that a*b = n and d(a) = d(b) with d = A000005 and a &lt;= b.
 * @author Gregory Morse
 */
public class A285313 extends LambdaSequence {

  /** Construct the sequence. */
  public A285313() {
    super(1, A285313::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf(d.compareTo(Z.valueOf(n)
      .divide(d)) <= 0 && Functions.SIGMA.z(0, d)
      .compareTo(Functions.SIGMA.z(0, Z.valueOf(n)
      .divide(d))) == 0
      ? 1
      : 0));
  }
}
