package irvine.oeis.a367;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A367632 Numbers k with at least one pair of adjacent divisors i,j of k with i &lt; j such that i' &gt; j'. Here, n' denotes the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A367632 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A367632() {
    super(1, A367632::hasDescent);
  }

  private static boolean hasDescent(final long n) {
    Z prev = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      final Z current = Functions.ARD.z(d);
      if (current.compareTo(prev) < 0) {
        return true;
      }
      prev = current;
    }
    return false;
  }
}
