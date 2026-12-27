package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.DivisorDigitFunctions;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A359627 Irregular table read by rows; the n-th row lists the divisors d of 2*n such that the binary expansions of d and 2*n have no common 1-bit.
 * @author Gregory Morse
 */
public class A359627 extends AbstractSequence {

  private long mN = 0;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  /** Construct the sequence. */
  public A359627() {
    super(1);
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> row = DivisorDigitFunctions.disjointDivisors(++mN);
      mTerms = row.iterator();
    }
    return mTerms.next();
  }
}
