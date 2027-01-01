package irvine.oeis.a210;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A210719 Numbers n for which phi(n) is different from phi(m) for all m &lt; n.
 * @author Gregory Morse
 */
public class A210719 extends Sequence1 {

  private final HashSet<Long> mSeen = new HashSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    while (!mSeen.add(Functions.PHI.l(++mN))) {
      // Skip repeated totients.
    }
    return Z.valueOf(mN);
  }
}
