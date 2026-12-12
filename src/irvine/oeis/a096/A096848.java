package irvine.oeis.a096;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A096848 Primes arising in A096847.
 * @author Gregory Morse
 */
public class A096848 extends PrependSequence {

  private static Z term(final Z m) {
    final FactorSequence fs = Jaguar.factor(m);
    return m.multiply(fs.sigma0()).subtract(fs.sigma());
  }

  /** Construct the sequence. */
  public A096848() {
    // At odd m the value is even; only m=3 yields a prime. At even m,
    // sigma(m) is odd exactly when the odd part is square.
    super(1, new FilterSequence(1, new SimpleTransformSequence(1, new UnionSequence(
      new LambdaSequence(1, n -> Z.valueOf(n).square().multiply(4)),
      new LambdaSequence(1, n -> Z.valueOf(n).square().multiply2())), A096848::term), ExactPrimePredicate::is), 2);
  }
}
