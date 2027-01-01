package irvine.oeis.a363;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363127 Number of non-modes in the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A363127 extends LambdaSequence {

  /** Construct the sequence. */
  public A363127() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final int max = fs.maxExponent();
      int count = 0;
      for (final Z p : fs.toZArray()) {
        if (fs.getExponent(p) < max) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
