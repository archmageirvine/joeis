package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A216157 Difference between the sum of the even divisors and the sum of the odd divisors of phi(n).
 * @author Gregory Morse
 */
public class A216157 extends LambdaSequence {

  /** Construct the sequence. */
  public A216157() {
    super(3, A216157::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Functions.PHI.z(n), d ->
      d.mod(Z.TWO)
      .compareTo(Z.ZERO) == 0
      ? d
      : Z.ZERO)
      .subtract(DivisorAggregate.sum(Functions.PHI.z(n), d ->
      d.mod(Z.TWO)
      .compareTo(Z.ZERO) != 0
      ? d
      : Z.ZERO));
  }
}
