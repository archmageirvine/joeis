package irvine.oeis.a100;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100002 Start with a sequence of 1's, then replace every other 1 with a 2; then replace every third of the remaining 1's with a 3 and every third of the remaining 2's with a 3; then replace every fourth remaining 1, 2 or 3 with a 4; and so on. The limiting sequence is shown here.
 * @author Gregory Morse
 */
public class A100002 extends Sequence1 {

  private final List<Long> mCounts = new ArrayList<>();
  private long mN = 0;

  @Override
  public Z next() {
    long rank = ++mN;
    int value = 1;
    // Once the rank is below the step, no later pass can change this term.
    for (int step = 2; step <= rank; ++step) {
      if (rank % step == 0) {
        while (mCounts.size() <= step) {
          mCounts.add(0L);
        }
        value = step;
        rank = mCounts.get(step) + 1;
        mCounts.set(step, rank);
      } else {
        rank -= rank / step;
      }
    }
    return Z.valueOf(value);
  }
}
