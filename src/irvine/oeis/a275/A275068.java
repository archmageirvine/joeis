package irvine.oeis.a275;

import java.util.TreeSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a022.A022344;

/**
 * A275068 Squarefree numbers in A022344.
 * @author Gregory Morse
 */
public class A275068 extends Sequence0 {

  private final A022344 mSeq = new A022344();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private long mN;

  @Override
  public Z next() {
    // With t = floor(phi*(n+1)), (t-phi*n)*(t+n/phi) > n.
    while (mPending.isEmpty() || mPending.first().compareTo(mN) > 0) {
      final Z v = mSeq.next();
      if (Predicates.SQUARE_FREE.is(v)) {
        mPending.add(v);
      }
      ++mN;
    }
    return mPending.pollFirst();
  }
}
