package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001617;

/**
 * A091401 Numbers n such that genus of group Gamma_0(n) is zero.
 * @author Georg Fischer, Gregory Morse
 */
public class A091401 extends FiniteSequence {

  A091401(final int genus) {
    super(1, FINITE, new Z[0]);
    final A001617 curve = new A001617();
    // g(X_0(n)) >= (n - 5 sqrt(n) - 8)/12, increasing for n >= 7.
    for (int n = 1; n <= 12 * genus + 8 + 5 * Math.sqrt(n); ++n) {
      if (curve.next().intValue() == genus) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A091401() {
    this(0);
  }
}
