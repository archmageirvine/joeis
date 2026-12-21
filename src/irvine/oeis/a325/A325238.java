package irvine.oeis.a325;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.PartitionFrequencies;
import irvine.oeis.Sequence1;

/**
 * A325238 First positive integer with each omega-sequence.
 * @author Gregory Morse
 */
public class A325238 extends Sequence1 {

  private final Set<String> mSeen = new HashSet<>();
  private long mN;

  @Override
  public Z next() {
    while (!mSeen.add(Arrays.toString(PartitionFrequencies.omega(++mN)))) {
      // Skip repeated profiles.
    }
    return Z.valueOf(mN);
  }
}
