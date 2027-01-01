package irvine.oeis.a222;

import java.util.List;

import irvine.math.z.Z;

/**
 * A222599 Irregular array of numbers T(n,k) such that the difference between the number of halving and tripling steps in the Collatz (3x+1) iteration is n.
 * @author Gregory Morse
 */
public class A222599 extends A222752 {

  @Override
  protected void fill(final List<Z> row, final int n) {
    for (int k = 0; k <= n; ++k) {
      final int start = row.size();
      oddStarts(row, n - k);
      for (int j = start; j < row.size(); ++j) {
        row.set(j, row.get(j).shiftLeft(k));
      }
    }
  }
}
