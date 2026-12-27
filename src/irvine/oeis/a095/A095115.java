package irvine.oeis.a095;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A095115 a(1)=1. Given a(1),...,a(n-1), to find a(n), let S = {a(1), ..., a(n-1), |a(2)-a(1)|, ..., |a(n-1)-a(n-2)|}. Let d be the smallest positive integer not in S. Then a(n) is the smallest one of a(n-1)-d and a(n-1)+d which is a positive integer not in S union {d}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095115 extends FiniteSequence {

  /** Construct the sequence. */
  public A095115() {
    super(1, FINITE, 1);
    final BitSet seen = new BitSet();
    int t = 1;
    seen.set(t);
    while (true) {
      final int d = seen.nextClearBit(1);
      seen.set(d);
      t = t > d && !seen.get(t - d) ? t - d : t + d;
      if (seen.get(t)) {
        return;
      }
      seen.set(t);
      add(Z.valueOf(t));
    }
  }
}
