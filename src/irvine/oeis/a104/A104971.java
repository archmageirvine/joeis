package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A104971 Numbers with 4 distinct digits {1,2,3,4} such that all adjacent digits(as well as first and last digits) are coprime.
 * @author Georg Fischer, Gregory Morse
 */
public class A104971 extends FiniteSequence {

  protected A104971(final int n) {
    super(1, FINITE, new Z[0]);
    final Permutation perm = new Permutation(n);
    int[] p;
    while ((p = perm.next()) != null) {
      int prev = p[n - 1] + 1;
      long value = 0;
      for (final int digit : p) {
        final int d = digit + 1;
        if (Functions.GCD.i(d, prev) != 1) {
          value = 0;
          break;
        }
        value = value * 10 + d;
        prev = d;
      }
      if (value != 0) {
        add(Z.valueOf(value));
      }
    }
  }

  /** Construct the sequence. */
  public A104971() {
    this(4);
  }
}
