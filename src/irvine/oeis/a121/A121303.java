package irvine.oeis.a121;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A121303 Triangle read by rows: T(n,k) is the number of compositions of n into k primes (i.e., ordered sequences of k primes having sum n; n&gt;=2, k&gt;=1).
 * @author Gregory Morse
 */
public class A121303 extends AbstractSequence {

  private final List<Z[]> mRows = new ArrayList<>();
  private int mN = 1;
  private int mK = 0;

  /** Construct the sequence. */
  public A121303() {
    super(2);
    mRows.add(new Z[] {Z.ONE});
    mRows.add(new Z[] {Z.ZERO});
  }

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      mK = 1;
      final Z[] row = new Z[++mN / 2 + 1];
      Arrays.fill(row, Z.ZERO);
      for (int p = 2; p <= mN; ++p) {
        if (Predicates.PRIME.is(p)) {
          final Z[] prev = mRows.get(mN - p);
          for (int k = 0; k < prev.length; ++k) {
            row[k + 1] = row[k + 1].add(prev[k]);
          }
        }
      }
      mRows.add(row);
    }
    return mRows.get(mN)[mK];
  }
}
