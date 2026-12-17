package irvine.oeis.a345;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A345405 Integers k such that k = (d1)_c + (d2)_c + ... + (dc)_c, where (d)_c denotes the descending factorial of d, c is the length of k and di is the i-th digit of k in base 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A345405 extends FiniteSequence {

  /** Construct the sequence. */
  public A345405() {
    super(1, FINITE, new Z[0]);
    // For lengths greater than 9 all falling factorials vanish.
    final long[] weights = new long[10];
    Arrays.fill(weights, 1);
    for (int length = 1; length <= 9; ++length) {
      for (int d = 0; d < weights.length; ++d) {
        weights[d] *= d - length + 1;
      }
      for (final Z n : DigitWeightFixedPoints.fixedLength(weights, length)) {
        add(n);
      }
    }
  }
}
