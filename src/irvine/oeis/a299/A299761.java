package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.DivisorDigitFunctions;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A299761 Irregular triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which row n lists the middle divisors of n, or 0 if there are no middle divisors of n.
 * @author Gregory Morse
 */
public class A299761 extends AbstractSequence {

  private long mN = 0;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  /** Construct the sequence. */
  public A299761() {
    super(1);
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> row = DivisorDigitFunctions.middle(++mN, 0);
      if (row.isEmpty()) {
        return Z.ZERO;
      }
      mTerms = row.iterator();
    }
    return mTerms.next();
  }
}
