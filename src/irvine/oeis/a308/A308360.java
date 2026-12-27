package irvine.oeis.a308;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A308360 Product of positive divisors d of n that are divisible by every prime that divides n.
 * @author Gregory Morse
 */
public class A308360 extends LambdaSequence {

  protected A308360(final boolean include) {
    super(1, n -> {
      final Z rad = Functions.RAD.z(n);
      Z prod = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.mod(rad).isZero() == include) {
          prod = prod.multiply(d);
        }
      }
      return prod;
    });
  }

  /** Construct the sequence. */
  public A308360() {
    this(true);
  }
}
