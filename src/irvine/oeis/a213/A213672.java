package irvine.oeis.a213;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CollatzDiscoveries;
import irvine.oeis.Sequence1;

/**
 * A213672 Final term in Collatz trajectory of n that did not appear in previous trajectories.
 * @author Gregory Morse
 */
public class A213672 extends Sequence1 {

  private final CollatzDiscoveries mDiscoveries = new CollatzDiscoveries();

  @Override
  public Z next() {
    final List<Z> terms = mDiscoveries.next();
    return terms.isEmpty() ? Z.ZERO : terms.get(terms.size() - 1);
  }
}
