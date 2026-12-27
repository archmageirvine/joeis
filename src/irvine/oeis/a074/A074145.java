package irvine.oeis.a074;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A074145 a(1) = 1; for n&gt;1, a(n) is the smallest previously unused natural number such that a(n) divides the sum of next a(n) terms.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A074145 extends FiniteSequence {

  /** Construct the sequence. */
  public A074145() {
    super(1, FINITE, new Z[0]);
    final List<Integer> sums = new ArrayList<>();
    sums.add(0);
    final Set<Integer> used = new HashSet<>();
    int sum = 0;
    while (true) {
      int candidate = 1;
      int step = 1;
      for (int i = 1; i < sums.size(); ++i) {
        final int m = sums.size() - i;
        if (sums.get(i) - sums.get(i - 1) == m) {
          final int residue = sums.get(i) - sum;
          if ((candidate - residue) % Functions.GCD.i(step, m) != 0) {
            return;
          }
          while ((candidate - residue) % m != 0) {
            candidate += step;
          }
          step = Functions.LCM.i(step, m);
        }
      }
      while (!used.add(candidate)) {
        candidate += step;
      }
      add(Z.valueOf(candidate));
      sum += candidate;
      sums.add(sum);
    }
  }
}
