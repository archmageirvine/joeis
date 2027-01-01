package irvine.oeis.a367;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367140 a(n) = Sum_{prime p|n} p^A001222(n).
 * @author Gregory Morse
 */
public class A367140 extends LambdaSequence {

  /** Construct the sequence. */
  public A367140() {
    super(1, n -> {
      final int k = Functions.BIG_OMEGA.i(n);
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        sum = sum.add(p.pow(k));
      }
      return sum;
    });
  }
}
