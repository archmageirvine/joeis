package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.DivisorDigitFunctions;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A375038 Irregular triangle read by rows T(n,k), n &gt;= 2, k &gt;= 1, in which row n lists the nonmiddle divisors of n.
 * @author Gregory Morse
 */
public class A375038 extends AbstractSequence {

  private long mN = 1;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  /** Construct the sequence. */
  public A375038() {
    super(2);
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> row = DivisorDigitFunctions.middle(++mN, 3);
      mTerms = row.iterator();
    }
    return mTerms.next();
  }
}
