package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A240817 a(1) = 1 for n &lt;= 5; thereafter a(n) = a(n-a(n-2))+a(n-a(n-5)) for n&gt;3.
 * @author Georg Fischer, Gregory Morse
 */
public class A240817 extends FiniteSequence {

  /** Construct the sequence. */
  public A240817() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 5; ++n) {
      add(Z.ONE);
    }
    for (int n = 6; ; ++n) {
      final int u = n - a(n - 2).intValueExact();
      final int v = n - a(n - 5).intValueExact();
      if (u < 1 || v < 1) {
        return;
      }
      add(a(u).add(a(v)));
    }
  }
}
