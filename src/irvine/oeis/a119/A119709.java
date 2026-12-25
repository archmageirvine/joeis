package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BinarySubstrings;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;

/**
 * A119709 Table where n-th row (of A078822(n) terms) contains the distinct nonnegative integers which, when written in binary, are substrings of n written in binary.
 * @author Gregory Morse
 */
public class A119709 extends Sequence0 {

  private long mN = -1;

  private Iterator<Long> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      final String word = Long.toBinaryString(++mN);
      final NavigableSet<Long> row = BinarySubstrings.positive(word);
      if (word.indexOf('0') >= 0) {
        row.add(0L);
      }
      mRow = row.iterator();
    }
    return Z.valueOf(mRow.next());
  }
}
