package irvine.oeis.a100;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A100995 If n is a prime power p^m, m &gt;= 1, then m, otherwise 0.
 * @author Gregory Morse
 */
public class A100995 extends LambdaSequence {

  /** Construct the sequence. */
  public A100995() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      return fs.omega() == 1 ? Z.valueOf(fs.bigOmega()) : Z.ZERO;
    });
  }
}
