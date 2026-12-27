package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A342157 Base-10 numbers m such that k*m = d||d||...||d (here || appears k-1 times), where k is the length of m, d is any m's digit and || represents concatenation.
 * @author Georg Fischer, Gregory Morse
 */
public class A342157 extends FiniteSequence {

  /** Construct the sequence. */
  public A342157() {
    super(1, FINITE, new Z[0]);
    add(Z.ZERO);
    int repunit = 0;
    for (int k = 1; k < 10; ++k) {
      repunit = repunit * 10 + 1;
      for (int d = 1; d <= 9; ++d) {
        final int m = d * repunit;
        if (m % k == 0) {
          final String s = String.valueOf(m / k);
          if (s.length() == k && s.indexOf('0' + d) >= 0) {
            add(Z.valueOf(m / k));
          }
        }
      }
    }
  }
}
