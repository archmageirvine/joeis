package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A119829 Diagonal sum of number triangle A119828.
 * @author Gregory Morse
 */
public class A119829 extends LambdaSequence {

  /** Construct the sequence. */
  public A119829() {
    super(0, A119829::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(Rationals.SINGLETON.sum(0, new Q(Z.valueOf(n))
      .divide(new Q(Z.TWO)).floor().longValueExact(), d ->
      new Q(Functions.FACTORIAL.z(2 * (n - d)))
      .divide(new Q(Functions.FACTORIAL.z(2 * d)))));
  }
}
