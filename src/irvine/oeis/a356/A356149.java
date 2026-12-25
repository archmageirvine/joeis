package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.BinarySubstrings;
import java.util.Collections;
import java.util.Iterator;

/**
 * A356149 Irregular table T(n, k), n &gt; 0, k = 1..A356148(n), read by rows; the n-th row contains, in ascending order, the distinct positive integers whose binary expansion appears as a substring in the binary expansion of n or its complement.
 * @author Gregory Morse
 */
public class A356149 extends Sequence1 {

  private long mN;

  private Iterator<Long> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = BinarySubstrings.withComplement(++mN).iterator();
    }
    return Z.valueOf(mRow.next());
  }
}
