package irvine.oeis.a369;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369874 a(n) is the constant term in the expansion of Product_{d|n} (x^d + 1 + 1/x^d).
 * @author Gregory Morse
 */
public class A369874 extends LambdaSequence {

  /** Construct the sequence. */
  public A369874() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisors();
      return SymmetricProductConstantTerm.constantTerm(d.length, k -> d[k - 1].intValueExact(), k -> 1, true);
    });
  }
}
