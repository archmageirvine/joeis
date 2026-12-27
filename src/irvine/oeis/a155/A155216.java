package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A155216 Number of decompositions of positive even numbers 2n into unordered sums of a prime and a prime or semiprime (Chen's partitions).
 * @author Gregory Morse
 */
public class A155216 extends Sequence1 {

  private final SparseAdditiveCounts mMixed = new SparseAdditiveCounts(0, false,
    SparseSupports.of(new A000040()), SparseSupports.of(new A001358()));
  private final SparseAdditiveCounts mPrimes = new SparseAdditiveCounts(0, false,
    SparseSupports.of(new A000040()), SparseSupports.of(new A000040()));
  private long mN = 0;

  /** Construct the sequence. */
  public A155216() {
    mMixed.next();
    mPrimes.next();
  }

  @Override
  public Z next() {
    ++mN;
    mMixed.next();
    mPrimes.next();
    final Z ordered = mPrimes.next();
    final Z diagonal = Z.valueOf(mN).isProbablePrime() ? Z.ONE : Z.ZERO;
    return mMixed.next().add(ordered.add(diagonal).divide2());
  }
}
