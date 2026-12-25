package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A133947 a(n) = the number of "non-isolated divisors" of n(n+1). A positive divisor, k, of n is non-isolated if (k-1) or (k+1) also divides n.
 * @author Gregory Morse
 */
public class A133947 extends LambdaSequence {

  /** Construct the sequence. */
  public A133947() {
    super(1, A133947::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n)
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
      : Z.ZERO);
  }
}
