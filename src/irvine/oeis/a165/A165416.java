package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.BinarySubstrings;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;

/**
 * A165416 Irregular array read by rows: The n-th row contains those distinct positive integers that each, when written in binary, occurs as a substring in binary n.
 * @author Gregory Morse
 */
public class A165416 extends Sequence1 {

  private long mN;

  private Iterator<Long> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      final String word = Long.toBinaryString(++mN);
      final NavigableSet<Long> row = BinarySubstrings.positive(word);
      mRow = row.iterator();
    }
    return Z.valueOf(mRow.next());
  }
}
