package irvine.oeis.a157;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A157195 a(n) = 0 if n is 1 or a prime, otherwise a(n) = product of the proper divisors of n.
 * @author Gregory Morse
 */
public class A157195 extends LambdaSequence {

  protected A157195(final boolean composite) {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      if (d.length < 3) {
        return Z.ZERO;
      }
      Z prod = Z.ONE;
      for (int k = 1; k < d.length; ++k) {
        if (composite ? !d[k].isPrime() : k < d.length - 1) {
          prod = prod.multiply(d[k]);
        }
      }
      return prod;
    });
  }

  /** Construct the sequence. */
  public A157195() {
    this(false);
  }
}
