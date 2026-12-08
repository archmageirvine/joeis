package irvine.oeis.a324;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A324544 a(n) = A009194(A250246(n)) = gcd(A250246(n), A324545(n)).
 * @author Gregory Morse
 */
public class A324544 extends LambdaSequence {

  /** Construct the sequence. */
  public A324544() {
    this(new EratosthenesFactorization());
  }

  private A324544(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      return fs.product().gcd(fs.sigma());
    });
  }
}
