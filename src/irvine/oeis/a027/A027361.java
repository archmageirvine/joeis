package irvine.oeis.a027;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A027361 Number of "sorted permutations": permutations that can occur as the output of the sorting procedure described by Knuth.
 * @author Gregory Morse
 */
public class A027361 extends Sequence0 {

  // Bousquet-Melou's canonical decreasing trees, counted by the first label in inorder.
  private final ArrayList<Z[]> mRows = new ArrayList<>();
  private Z mTotal = Z.ONE;

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    row[n] = mTotal; // No left child.
    for (int l = 1; l < n - 1; ++l) {
      final Z[] left = mRows.get(l);
      final Z[] right = mRows.get(n - 1 - l);
      Z valid = Z.ZERO;
      // The first label on the right must be below the root h of the left subtree.
      for (int h = l + 1; h < n; ++h) {
        valid = valid.add(right[h - l]);
        row[h] = row[h].add(valid.multiply(left[l]).multiply(Binomial.binomial(h - 1, l - 1)));
        for (int i = 1; i < l; ++i) {
          final Z count = valid.multiply(left[i]);
          for (int k = i; k <= h - l + i; ++k) {
            // The i-th smallest label on the left has global rank k.
            row[k] = row[k].add(count.multiply(Binomial.binomial(k - 1, i - 1)).multiply(Binomial.binomial(h - k - 1, l - i - 1)));
          }
        }
      }
    }
    mRows.add(row);
    mTotal = Z.ZERO;
    for (final Z t : row) {
      mTotal = mTotal.add(t);
    }
    return mTotal;
  }
}
