package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A353303 Number of factorizations of n into factors k &gt; 1 for which A156552(k) is a multiple of three.
 * @author Gregory Morse
 */
public class A353303 extends CachedSequence {

  /** Construct the sequence. */
  public A353303() {
    this(new CachedSequence(1, n -> Z.valueOf(DoudnaTree.rank(n).mod(3))));
  }

  private A353303(final CachedSequence residue) {
    super(1, n -> count(n, Z.TWO, residue));
  }

  private static Z count(final Z n, final Z least, final CachedSequence residue) {
    if (n.isOne()) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.compareTo(least) >= 0 && residue.a(d).isZero()) {
        final Z rest = n.divide(d);
        if (rest.isOne() || rest.compareTo(d) >= 0) {
          total = total.add(count(rest, d, residue));
        }
      }
    }
    return total;
  }
}
