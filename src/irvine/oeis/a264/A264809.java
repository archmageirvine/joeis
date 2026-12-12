package irvine.oeis.a264;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.group.AbelianGroupTypes;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A264809 Irregular array read by rows: row n contains the invariant factors of every (up to isomorphism) abelian group of order n for n&gt;=2.
 * @author Gregory Morse
 */
public class A264809 extends AbstractSequence {

  private Z mN = Z.ONE;
  private Iterator<Z> mRow = Collections.emptyIterator();

  /** Construct the sequence. */
  public A264809() {
    super(2);
  }

  private static int compare(final List<Z> a, final List<Z> b) {
    for (int i = a.size() - 1, j = b.size() - 1; i >= 0 && j >= 0; --i, --j) {
      final int c = b.get(j).compareTo(a.get(i));
      if (c != 0) {
        return c;
      }
    }
    return Integer.compare(b.size(), a.size());
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mN = mN.add(1);
      final List<List<Z>> groups = AbelianGroupTypes.types(mN);
      groups.sort(A264809::compare);
      final List<Z> row = new ArrayList<>();
      for (final List<Z> group : groups) {
        for (int k = group.size() - 1; k >= 0; --k) {
          row.add(group.get(k));
        }
      }
      mRow = row.iterator();
    }
    return mRow.next();
  }
}
