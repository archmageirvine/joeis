package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A239525 For 0 &lt;= n &lt;= 100, a(n) is smallest integer N such that some positive x/N rounds to n%, with x &gt; 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A239525 extends FiniteSequence {

  /** Construct the sequence. */
  public A239525() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 100; ++n) {
      int d = 1;
      while (Math.abs(100 * Math.max(1, (n * d + 50) / 100) - n * d) * 2 > d) {
        ++d;
      }
      add(Z.valueOf(d));
    }
  }
}
