package irvine.oeis.a360;

import java.util.HashSet;
import java.util.Set;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a326.A326567;

/**
 * A360008 Positions of first appearances in the sequence giving the mean of prime indices (A326567/A326568).
 * @author Gregory Morse
 */
public class A360008 extends Sequence1 {

  private final A326567 mSource = new A326567();
  private final Set<Q> mSeen = new HashSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      if (mSeen.add(++mN == 1 ? Q.ONE : mSource.mean(mN))) {
        return Z.valueOf(mN);
      }
    }
  }
}
