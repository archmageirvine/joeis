package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.CollatzDiscoveries;
import irvine.oeis.Sequence1;

/**
 * A222118 Number of terms in Collatz (3x+1) trajectory of n that did not appear in previous trajectories.
 * @author Gregory Morse
 */
public class A222118 extends Sequence1 {

  private final CollatzDiscoveries mDiscoveries = new CollatzDiscoveries();

  @Override
  public Z next() {
    return Z.valueOf(mDiscoveries.next().size());
  }
}
