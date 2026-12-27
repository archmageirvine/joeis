package irvine.oeis.a162;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A162554 Triples of numbers {n1 &lt; n2 &lt; n3} such that {n1, n2, n3}^2 together use exactly 9 decimals 1..9, sorted first by n1, then by n2, and by n3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162554 extends FiniteSequence {

  /** Construct the sequence. */
  public A162554() {
    super(1, FINITE, new Z[0]);
    // Each square has at most seven digits, leaving at least one for each other square.
    final List<Integer> roots = new ArrayList<>();
    final List<Integer> masks = new ArrayList<>();
    for (int n = 1; n * n < 10000000; ++n) {
      final int mask = Functions.SYNDROME.i(n * n);
      if ((mask & 1) == 0 && Integer.bitCount(mask) == Integer.toString(n * n).length()) {
        roots.add(n);
        masks.add(mask);
      }
    }
    for (int i = 0; i < roots.size(); ++i) {
      for (int j = i + 1; j < roots.size(); ++j) {
        if ((masks.get(i) & masks.get(j)) == 0) {
          final int needed = 1022 ^ masks.get(i) ^ masks.get(j);
          for (int k = j + 1; k < roots.size(); ++k) {
            if (masks.get(k) == needed) {
              add(Z.valueOf(roots.get(i)));
              add(Z.valueOf(roots.get(j)));
              add(Z.valueOf(roots.get(k)));
            }
          }
        }
      }
    }
  }
}
