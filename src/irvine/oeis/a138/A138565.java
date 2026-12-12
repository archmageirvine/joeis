package irvine.oeis.a138;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.group.AbelianGroupTypes;
import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A138565 Array read by rows: T(n,k) is the number of automorphisms of the k-th Abelian group of order n, where the ordering is such that the rows are nondecreasing.
 * @author Gregory Morse
 */
public class A138565 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mN = mN.add(1);
      final List<Z> counts = new ArrayList<>();
      for (final List<Z> factors : AbelianGroupTypes.types(mN)) {
        counts.add(UnitGroup.automorphismsOf(factors));
      }
      Collections.sort(counts);
      mRow = counts.iterator();
    }
    return mRow.next();
  }
}
