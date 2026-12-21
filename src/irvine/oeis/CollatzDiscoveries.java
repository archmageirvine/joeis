package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Terms seen for the first time in successive Collatz trajectories.
 * @author Gregory Morse
 */
public class CollatzDiscoveries {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mN = Z.ZERO;

  /**
   * Advance to the next starting value.
   * @return previously unseen terms in order of occurrence
   */
  public List<Z> next() {
    mN = mN.add(1);
    final List<Z> terms = new ArrayList<>();
    Z x = mN;
    // Once a known value is reached, the entire remaining suffix is known.
    while (mSeen.add(x)) {
      terms.add(x);
      if (Z.ONE.equals(x)) {
        break;
      }
      x = Functions.COLLATZ.z(x);
    }
    return terms;
  }

  /**
   * Test membership in the union of the trajectories so far.
   * @param n number to test
   * @return whether the number has occurred
   */
  public boolean contains(final Z n) {
    return mSeen.contains(n);
  }
}
