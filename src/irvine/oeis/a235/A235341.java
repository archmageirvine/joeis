package irvine.oeis.a235;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A235341 Positive integers a such that there exist b, c with 1/a + 1/b + 1/c = 1/3 and a &gt;= b &gt;= c.
 * @author Georg Fischer, Gregory Morse
 */
public class A235341 extends FiniteSequence {

  /** Construct the sequence. */
  public A235341() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>();
    // 1/a <= 1/b <= 1/c, so c <= 9 and (c-3)/(3c) <= 2/b.
    for (int c = 4; c <= 9; ++c) {
      for (int b = c; b * (c - 3) <= 6 * c; ++b) {
        final int d = b * c - 3 * (b + c);
        if (d > 0 && 3 * b * c % d == 0) {
          values.add(3 * b * c / d);
        }
      }
    }
    for (final int a : values) {
      add(Z.valueOf(a));
    }
  }
}
