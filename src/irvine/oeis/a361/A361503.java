package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a359.A359804;

/**
 * A361503 a(1)=2; thereafter a(n) = smallest prime that does not divide b(n-1)*b(n), where b(k) = A359804(k).
 * @author Gregory Morse
 */
public class A361503 extends Sequence1 {

  private final A359804 mSource = new A359804();

  /** Construct the sequence. */
  public A361503() {
    mSource.next();
  }

  @Override
  public Z next() {
    mSource.next();
    return mSource.selectedPrime();
  }
}
