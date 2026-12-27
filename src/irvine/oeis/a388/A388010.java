package irvine.oeis.a388;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.DivisorDigitFunctions;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A388010 Irregular table T(n, k), n &gt; 0, k = 1..A246600(n), read by rows; the n-th row lists the divisors d of n such that the binary representation of d can be obtained from the binary representation of n by changing any number of 1's to 0's.
 * @author Gregory Morse
 */
public class A388010 extends AbstractSequence {

  private long mN = 0;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  /** Construct the sequence. */
  public A388010() {
    super(1);
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> row = DivisorDigitFunctions.containedDivisors(++mN);
      mTerms = row.iterator();
    }
    return mTerms.next();
  }
}
