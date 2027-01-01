package irvine.oeis.a179;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A179955 Numbers whose sum of digits is 10 and which contain no 0 digits.
 * @author Gregory Morse
 */
public class A179955 extends FiniteSequence {

  private static void search(final TreeSet<Z> terms, final long n, final int sum) {
    if (sum == 0) {
      terms.add(Z.valueOf(n));
    } else {
      for (int d = 1; d <= Math.min(sum, 9); ++d) {
        search(terms, 10 * n + d, sum - d);
      }
    }
  }

  private static TreeSet<Z> terms() {
    final TreeSet<Z> terms = new TreeSet<>();
    search(terms, 0, 10);
    return terms;
  }

  /** Construct the sequence. */
  public A179955() {
    super(1, FINITE, terms());
  }
}
