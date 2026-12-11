package irvine.oeis.a138;

import irvine.factor.prime.Fast;
import irvine.math.group.PrimitiveRoots;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A138305 Irregular triangle of prime primitive roots of prime(n).
 * @author Gregory Morse
 */
public class A138305 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private long mP = 2;
  private long[] mRow = new long[0];
  private int mK = 0;

  /** Construct the sequence. */
  public A138305() {
    super(2);
  }

  @Override
  public Z next() {
    while (mK == mRow.length) {
      mP = mPrime.nextPrime(mP);
      mRow = new PrimitiveRoots(mP).sorted(Predicates.PRIME::is);
      mK = 0;
    }
    return Z.valueOf(mRow[mK++]);
  }
}
