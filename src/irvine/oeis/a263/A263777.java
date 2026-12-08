package irvine.oeis.a263;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A263777 Number of inversion sequences avoiding pattern 201 (or 210).
 * @author Gregory Morse
 */
public class A263777 extends Sequence0 {

  private Z[][] mT = {};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Equations (4) and (5) of Corteel et al., Patterns in Inversion
    // Sequences I, arXiv:1510.05434. The index p is stored as p + 1.
    final Z[][] next = new Z[mN][];
    final Z[] column = new Z[mN];
    Arrays.fill(column, Z.ZERO);
    Z total = Z.ZERO;
    Z binomial = Z.ONE;
    for (int k = 0; k < mN; ++k) {
      final Z[] row = new Z[k + 1];
      row[0] = binomial.multiply(mN - k).divide(mN);
      binomial = binomial.multiply(mN + (long) k).divide(k + 1);
      total = total.add(row[0]);
      final Z[] old = k < mT.length ? mT[k] : null;
      Z prefix = old == null ? Z.ZERO : old[0];
      for (int p = 1; p <= k; ++p) {
        if (old != null) {
          prefix = prefix.add(old[p]);
          column[p] = column[p].add(old[p]);
        }
        row[p] = prefix.add(column[p]);
        total = total.add(row[p]);
      }
      next[k] = row;
    }
    mT = next;
    return total;
  }
}
