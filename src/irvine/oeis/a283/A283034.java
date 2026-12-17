package irvine.oeis.a283;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A283034 Numbers k such that k = (sum of digits of k)^(last digit of k).
 * @author Georg Fischer, Gregory Morse
 */
public class A283034 extends FiniteSequence {

  /** Construct the sequence. */
  public A283034() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> set = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      for (int k = 1; k <= 9 * d * Functions.DIGIT_LENGTH.i(k); ++k) {
        final Z n = Z.valueOf(k).pow(d);
        if (n.mod(10) == d && Functions.DIGIT_SUM.i(n) == k) {
          set.add(n);
        }
      }
    }
    for (final Z n : set) {
      add(n);
    }
  }
}
