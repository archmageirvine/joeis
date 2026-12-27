package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A343903 a(n) = Sum{i=1..A343901(n)} n (mod A343902(n, i)^2).
 * @author Gregory Morse
 */
public class A343903 extends LambdaSequence {

  /** Construct the sequence. */
  public A343903() {
    super(1, A343903::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Functions.PHI.z(n), d ->
      Z.valueOf(d.add(Z.ONE).isProbablePrime()
      ? 1
      : 0)
      .multiply(Z.valueOf(n)).mod(d.add(Z.ONE)
      .square()));
  }
}
