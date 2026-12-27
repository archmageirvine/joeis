package irvine.oeis.a128;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A128761 Number of compositions of n with parts in N which avoid the consecutive pattern 123.
 * @author Gregory Morse
 */
public class A128761 extends Sequence0 {

  private final List<Z[]> mAll = new ArrayList<>();
  private final List<Z[]> mNotAscending = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mAll.size();
    final Z[] all = new Z[n + 1];
    final Z[] down = new Z[n + 1];
    all[0] = Z.ZERO;
    down[0] = Z.ZERO;
    for (int part = 1; part <= n; ++part) {
      final int left = n - part;
      final int cutoff = Math.min(left, part - 1);
      final Z[] a = mAll.get(left);
      final Z d = left == 0 ? Z.ONE : a[left].subtract(a[cutoff]);
      // An ascent may extend only a prefix not already ending with an ascent.
      final Z u = mNotAscending.get(left)[cutoff];
      all[part] = all[part - 1].add(d).add(u);
      down[part] = down[part - 1].add(d);
    }
    mAll.add(all);
    mNotAscending.add(down);
    return n == 0 ? Z.ONE : all[n];
  }
}
