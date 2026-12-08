package irvine.oeis.a346;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A346486 a(1) = 1; for n &gt; 1, a(n) = A020639(n) * a(A302044(n)).
 * @author Gregory Morse
 */
public class A346486 extends LambdaSequence {

  /** Construct the sequence. */
  public A346486() {
    this(new EratosthenesFactorization());
  }

  private A346486(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      Z radical = Z.ONE;
      for (final Z p : fs.toZArray()) {
        radical = radical.multiply(p);
      }
      return radical;
    });
  }
}
