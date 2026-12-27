package irvine.oeis.a027;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A027747 a(n) = n^n^n^..^n (6-n terms, n&lt;=5).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A027747 extends FiniteSequence {

  /** Construct the sequence. */
  public A027747() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 5; ++n) {
      Z power = Z.ONE;
      for (int k = 0; k < 6 - n; ++k) {
        power = Z.valueOf(n).pow(power.intValueExact());
      }
      add(power);
    }
  }
}
