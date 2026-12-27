package irvine.oeis.a004;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A004195 The numbers not expressible as the sum of 4 distinct nonzero squares can be written D*4^n union E. This is D.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A004195 extends FiniteSequence {

  static List<Z> exceptions(final boolean persistent) {
    // Halter-Koch: all odd m > 157 are representable. So are their doubles:
    // replace each pair a,b by a+b, |a-b|. The pairs differ in parity.
    final int limit = 2 * 157;
    final A004441 seq = new A004441();
    final BitSet missing = new BitSet();
    int k;
    while ((k = seq.next().intValueExact()) <= 4 * limit) {
      missing.set(k);
    }
    // A representation of 16n has all roots even (reduce modulo 8).
    // Thus an exception n persists precisely when 4n is also missing.
    final List<Z> res = new ArrayList<>();
    for (int n = 1; n <= limit; ++n) {
      if (n % 4 != 0 && missing.get(n) && missing.get(4 * n) == persistent) {
        res.add(Z.valueOf(n));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A004195() {
    super(1, FINITE, exceptions(true));
  }
}
