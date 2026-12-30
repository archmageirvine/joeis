package irvine.oeis.a296;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.MultisetComponents;
import irvine.oeis.triangle.Triangle;

/**
 * A296372 Triangle read by rows: T(n,k) is the number of normal sequences of length n whose standard factorization into Lyndon words (aperiodic necklaces) has k factors.
 * @author Gregory Morse
 */
public class A296372 extends Triangle {

  private final List<MultisetComponents> mCounts = new ArrayList<>();

  /** Construct the sequence. */
  public A296372() {
    setOffset(1);
  }

  private MultisetComponents counts(final int alphabet) {
    // All words are multisets of Lyndon factors; the number of types
    // of each size is the number of primitive necklaces.
    return new MultisetComponents(1, new LambdaSequence(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        sum = sum.add(Z.valueOf(alphabet).pow(n / d.longValueExact()).multiply(Functions.MOBIUS.i(d)));
      }
      return sum.divide(n);
    }));
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (mCounts.size() <= n) {
      mCounts.add(counts(n + 1));
    }
    // Successive forward differences count words using every letter.
    final Z[] row = new Z[n + 2];
    row[0] = Z.ZERO;
    for (int j = 1; j < row.length; ++j) {
      row[j] = mCounts.get(j - 1).count(n + 1, k + 1);
    }
    Z sum = Z.ZERO;
    for (int i = 1; i < row.length; ++i) {
      for (int j = 0; j + i < row.length; ++j) {
        row[j] = row[j + 1].subtract(row[j]);
      }
      sum = sum.add(row[0]);
    }
    return sum;
  }
}
