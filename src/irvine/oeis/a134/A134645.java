package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A134645 Number of 2n X 3n (0,1,2)-matrices with every row sum 3 and column sum 2.
 * @author Gregory Morse
 */
public class A134645 extends LambdaSequence {

  /** Construct the sequence. */
  public A134645() {
    super(1, A134645::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(3 * n)
      .multiply(Functions.FACTORIAL.z(2 * n)))
      .divide(new Q(Z.valueOf(288)
      .pow(n)))
      .multiply(Rationals.SINGLETON.sum(0, 2 * n, d ->
      new Q(Functions.FACTORIAL.z((6 * n) - (2 * d))
      .multiply(Z.valueOf(6)
      .pow(d)))
      .divide(new Q(Functions.FACTORIAL.z(d)
      .multiply(Functions.FACTORIAL.z((3 * n) - d))
      .multiply(Functions.FACTORIAL.z((2 * n) - d)))))));
  }
}
