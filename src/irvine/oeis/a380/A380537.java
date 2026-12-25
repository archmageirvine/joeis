package irvine.oeis.a380;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A380537 Numbers k such that k is a multiple of A351566(k), where A351566 is the radix prime of the second least significant nonzero digit in the primorial base expansion of n, or 1 if there is no such digit.
 * @author Gregory Morse
 */
public class A380537 extends FilterSequence {

  /** Construct the sequence. */
  public A380537() {
    super(1, new A000027(), A380537::matches);
  }

  static boolean matches(final Z n) {
    final List<Z> d = PrimorialDigits.digits(n);
    boolean found = false;
    for (int k = d.size() - 1; k >= 0; --k) {
      if (!d.get(k).isZero()) {
        if (found) {
          return n.mod(Functions.PRIME.l(d.size() - k)) == 0;
        }
        found = true;
      }
    }
    return true;
  }
}
