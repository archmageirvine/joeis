package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.BinarySubstrings;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;

/**
 * A225243 Irregular triangle read by rows, where row n contains the distinct primes that are contained in the binary representation of n as substrings; first row = [1] by convention.
 * @author Gregory Morse
 */
public class A225243 extends Sequence1 {

  private long mN;

  private Iterator<Long> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      if (mN == 0) {
        ++mN;
        return Z.ONE;
      }
      final String word = Long.toBinaryString(++mN);
      final NavigableSet<Long> row = BinarySubstrings.positive(word);
      row.removeIf(k -> !Z.valueOf(k).isProbablePrime());
      mRow = row.iterator();
    }
    return Z.valueOf(mRow.next());
  }
}
