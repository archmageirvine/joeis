package irvine.oeis.a345;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A345680 Nonnegative integers whose trajectory under iteration of taking the absolute value of the alternating sum of the squares of the digits (A257588) includes zero.
 * @author Gregory Morse
 */
public class A345680 extends FilterSequence {

  /** Construct the sequence. */
  public A345680() {
    super(1, new A001477(), n -> {
      final Set<Z> seen = new HashSet<>();
      Z k = n;
      while (!k.isZero() && seen.add(k)) {
        long sum = 0;
        for (final char c : k.toString().toCharArray()) {
          final int d = c - '0';
          sum = d * d - sum;
        }
        k = Z.valueOf(Math.abs(sum));
      }
      return k.isZero();
    });
  }
}
