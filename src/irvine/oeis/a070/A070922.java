package irvine.oeis.a070;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A070922 First palindromic prime pyramids with a(1)=2 such that (number of digits in a(n+1)) = (number of digits in a(n)) + 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A070922 extends FiniteSequence {

  private static Z tallest(final Z n, final Z power, final boolean larger) {
    Z best = n;
    for (int k = 1; k < 10; k += 2) {
      final Z p = power.multiply(k).add(n.multiply(10)).add(k);
      if (p.isProbablePrime()) {
        final Z t = tallest(p, power.multiply(100), larger);
        if (t.toString().length() > best.toString().length() || (t.toString().length() == best.toString().length() && (t.compareTo(best) > 0) == larger)) {
          best = t;
        }
      }
    }
    return best;
  }

  protected A070922(final boolean larger) {
    super(1, FINITE, new Z[0]);
    // The two tallest pyramids are ordered by their final term.
    final String s = tallest(Z.TWO, Z.valueOf(100), larger).toString();
    for (int k = s.length() / 2; k >= 0; --k) {
      add(new Z(s.substring(k, s.length() - k)));
    }
  }

  /** Construct the sequence. */
  public A070922() {
    this(false);
  }
}
