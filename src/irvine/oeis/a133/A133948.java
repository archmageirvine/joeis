package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A133948 a(n) = the number of "isolated divisors" of n(n+1). A positive divisor, k, of n is isolated if neither (k-1) nor (k+1) divides n.
 * @author Gregory Morse
 */
public class A133948 extends LambdaSequence {

  /** Construct the sequence. */
  public A133948() {
    super(1, A133948::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)), d ->
      Z.ONE)
      .subtract(DivisorAggregate.sum(Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)), d ->
      (d.compareTo(Z.ONE) > 0
      ? Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)).mod(d.multiply(d.subtract(Z.ONE)))
      .compareTo(Z.ZERO) == 0
      : false) || Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)).mod(d.multiply(d.add(Z.ONE)))
      .compareTo(Z.ZERO) == 0
      ? Z.ONE
      : Z.ZERO));
  }
}
