package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.DivisorDigitFunctions;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A303297 List of middle divisors: for every positive integer that has middle divisors, add its middle divisors to the sequence.
 * @author Gregory Morse
 */
public class A303297 extends AbstractSequence {

  private long mN = 0;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  /** Construct the sequence. */
  public A303297() {
    super(1);
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> row = DivisorDigitFunctions.middle(++mN, 0);
      mTerms = row.iterator();
    }
    return mTerms.next();
  }
}
