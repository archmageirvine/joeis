package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305611 Number of distinct positive subset-sums of the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A305611 extends LambdaSequence {

  /** Construct the sequence. */
  public A305611() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z sums = Z.ONE;
      for (final Z p : fs.toZArray()) {
        for (int i = 0; i < fs.getExponent(p); ++i) {
          sums = sums.or(sums.shiftLeft(p.longValueExact()));
        }
      }
      return Z.valueOf(sums.bitCount() - 1);
    });
  }
}
