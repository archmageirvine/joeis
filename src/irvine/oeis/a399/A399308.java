package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A399308 The periodic cycle of 70 in the "Lucas-Collatz" function: a(0)=70; for n&gt;0, if a(n-1) is Lucas-odd (A399306), then a(n)=2*a(n-1); if a(n-1) is Lucas-even (A399305), then a(n) is the integer whose minimal Lucas representation (A130310) results from removing the final 0 of A130310(a(n-1)).
 * @author Sean A. Irvine
 */
public class A399308 extends FiniteSequence {

  private static long step(final long n) {
    // Shift the greedy Lucas digits right, replacing each L(k) by L(k-1).
    long r = n;
    long shifted = 0;
    while (r > 2) {
      // The suffix L(3)+L(1) would shift to the forbidden L(2)+L(0).
      if (r == 5) {
        return 2 * n;
      }
      int k = 2;
      while (Functions.LUCAS.l(k + 1) <= r) {
        ++k;
      }
      r -= Functions.LUCAS.l(k);
      shifted += Functions.LUCAS.l(k - 1);
    }
    // A final L(0) cannot shift. A final L(1) becomes L(0).
    return r == 2 ? 2 * n : shifted + 2 * r;
  }

  /** Construct the sequence. */
  public A399308() {
    super(0, FINITE, new Z[0]);
    long n = 70;
    do {
      add(Z.valueOf(n));
      n = step(n);
    } while (n != 70);
    add(Z.valueOf(n));
  }
}
