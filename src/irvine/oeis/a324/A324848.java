package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324848 Number of prime indices of n (counted with multiplicity) that divide n.
 * @author Gregory Morse
 */
public class A324848 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param distinct count each prime index at most once
   * @param skipOne ignore the prime index 1
   */
  protected A324848(final boolean distinct, final boolean skipOne) {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      int count = 0;
      for (final Z p : fs.toZArray()) {
        final long i = Functions.PRIME_PI.l(p);
        if ((!skipOne || i > 1) && n % i == 0) {
          count += distinct ? 1 : fs.getExponent(p);
        }
      }
      return Z.valueOf(count);
    });
  }

  /** Construct the sequence. */
  public A324848() {
    this(false, false);
  }
}
