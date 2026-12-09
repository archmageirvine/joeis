package irvine.oeis.a349;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a099.A099377;

/**
 * A349473 Irregular triangle read by rows: the n-th row contains the elements in the continued fraction of the harmonic mean of the divisors of n.
 * harmonic mean of the divisors of n.
 * @author Gregory Morse
 */
public class A349473 extends A099377 {

  /** Construct the sequence. */
  public A349473() {
    super();
  }

  private Iterator<Z> mCurrent = Collections.emptyIterator();

  @Override
  protected Z select(final Q mean) {
    mCurrent = ContinuedFractionUtils.continuedFraction(mean).iterator();
    return mCurrent.next();
  }

  @Override
  public Z next() {
    return mCurrent.hasNext() ? mCurrent.next() : super.next();
  }
}
