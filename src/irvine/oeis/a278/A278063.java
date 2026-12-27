package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A278063 Relative of Hofstadter Q-sequence: a(n) = n for 1 &lt;= n &lt;= 11; a(n) = a(n-a(n-1)) + a(n-a(n-2)) for n &gt; 11.
 * @author Georg Fischer, Gregory Morse
 */
public class A278063 extends FiniteSequence {

  A278063(final int seeds) {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= seeds; ++n) {
      add(Z.valueOf(n));
    }
    for (int n = seeds + 1; ; ++n) {
      final int i = n - a(n - 1).intValue();
      final int j = n - a(n - 2).intValue();
      if (i < 1 || j < 1) {
        break;
      }
      add(a(i).add(a(j)));
    }
  }

  /** Construct the sequence. */
  public A278063() {
    this(11);
  }
}
