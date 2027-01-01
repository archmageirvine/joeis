package irvine.oeis.a334;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334933 a(n) = Product_{p|n, p&lt;n, p prime} omega(n/p).
 * @author Gregory Morse
 */
public class A334933 extends LambdaSequence {

  /** Construct the sequence. */
  public A334933() {
    super(1, n -> {
      Z prod = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (p.compareTo(n) < 0) {
          prod = prod.multiply(Functions.OMEGA.i(Z.valueOf(n).divide(p)));
        }
      }
      return prod;
    });
  }
}
