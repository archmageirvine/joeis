package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328023 Heinz number of the multiset of differences between consecutive divisors of n.
 * @author Gregory Morse
 */
public class A328023 extends LambdaSequence {

  /** Construct the sequence. */
  public A328023() {
    super(1, A328023::encode);
  }

  private static Z encode(final long n) {
    Z result = Z.ONE;
    Z previous = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.compareTo(previous) > 0) {
        result = result.multiply(Functions.PRIME.z(d.subtract(previous)));
      }
      previous = d;
    }
    return result;
  }
}
