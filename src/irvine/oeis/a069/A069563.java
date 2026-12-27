package irvine.oeis.a069;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A069563 a(1) = 1, a(2) = 4; for n &gt; 2, a(n) = k*a(n-1) + 1 where k is smallest number &gt; 1 such that k*a(n-1) + 1 is a multiple of n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A069563 extends FiniteSequence {

  /** Construct the sequence. */
  public A069563() {
    super(1, FINITE, Z.ONE, Z.FOUR);
    long t = 4;
    for (long n = 3; Functions.GCD.l(t, n) == 1; ++n) {
      long k = 2;
      while ((k * t + 1) % n != 0) {
        ++k;
      }
      t = k * t + 1;
      add(Z.valueOf(t));
    }
  }
}
