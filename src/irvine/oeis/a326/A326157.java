package irvine.oeis.a326;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A326157 Squarefree numbers whose product of prime indices is twice their sum of prime indices.
 * @author Georg Fischer
 */
public class A326157 extends FiniteSequence {

  // Complete a prefix of indices by solving (product - 2) * last = 2 * sum.
  private static void complete(final TreeSet<Z> res, final int product, final int sum, final int max, final Z value) {
    final int d = product - 2;
    if (d > 0 && 2 * sum % d == 0 && 2 * sum / d > max) {
      res.add(value.multiply(Functions.PRIME.z(2 * sum / d)));
    }
  }

  private static TreeSet<Z> solutions() {
    // For t distinct indices the sum/product ratio is at most (1+...+t)/t!,
    // less than 1/2 for t >= 4. The product excluding the largest is < 2t.
    final TreeSet<Z> res = new TreeSet<>();
    for (int i = 1; i < 4; ++i) {
      final Z p = Functions.PRIME.z(i);
      complete(res, i, i, i, p);
      for (int j = i + 1; i * j < 6; ++j) {
        complete(res, i * j, i + j, j, p.multiply(Functions.PRIME.z(j)));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A326157() {
    super(1, FINITE, solutions());
  }
}
