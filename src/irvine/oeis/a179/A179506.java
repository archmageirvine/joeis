package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a169.A169911;

/**
 * A179506 Semiprimes in carryless digital root arithmetic in base 10.
 * @author Gregory Morse
 */
public class A179506 extends Sequence1 {

  private final A169911 mPrimes = new A169911();
  private Z mP = mPrimes.next();
  private final List<List<Z>> mBlocks = new ArrayList<>();
  private Iterator<Z> mValues = Collections.emptyIterator();

  @Override
  public Z next() {
    while (!mValues.hasNext()) {
      final int index = mBlocks.size();
      final List<Z> block = new ArrayList<>();
      while (mP.toString().length() == index + 1) {
        block.add(mP);
        mP = mPrimes.next();
      }
      mBlocks.add(block);
      final TreeSet<Z> values = new TreeSet<>();
      for (int i = 0; i <= index / 2; ++i) {
        for (final Z a : mBlocks.get(i)) {
          for (final Z b : mBlocks.get(index - i)) {
            if (i != index - i || a.compareTo(b) <= 0) {
              values.add(A169911.product(a, b));
            }
          }
        }
      }
      mValues = values.iterator();
    }
    return mValues.next();
  }
}
