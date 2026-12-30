package irvine.oeis.a084;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A084425 Let b(0) = n, b(2*k+1) = c, where c &gt; b(m) is the smallest number such that gcd(c,b(2*k))=1, b(2*k+2) = e where e &lt; b(m) is the smallest number such that gcd(e,b(2*k+1))=1 for m = 0..2*k, until reaching e = 1. Then a(n) = the last c.
 * @author Gregory Morse
 */
public class A084425 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    // As in the examples, alternate unused values above and below n.
    final HashSet<Long> used = new HashSet<>();
    long lo = ++mN;
    long hi;
    do {
      hi = mN;
      while (used.contains(++hi) || Functions.GCD.l(hi, lo) != 1) {
        // Try the next higher value.
      }
      used.add(hi);
      lo = mN;
      while (used.contains(--lo) || Functions.GCD.l(hi, lo) != 1) {
        // Try the next lower value.
      }
      used.add(lo);
    } while (lo > 1);
    return Z.valueOf(hi);
  }
}
