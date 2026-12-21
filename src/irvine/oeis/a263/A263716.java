package irvine.oeis.a263;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CollatzDiscoveries;
import irvine.oeis.Sequence0;

/**
 * A263716 Irregular triangle read by rows: numbers in the Collatz conjecture in the order of their first appearance.
 * @author Gregory Morse
 */
public class A263716 extends Sequence0 {

  private final CollatzDiscoveries mDiscoveries = new CollatzDiscoveries();
  private Iterator<Z> mTerms = Collections.emptyIterator();

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> terms = mDiscoveries.next();
      mTerms = terms.iterator();
    }
    return mTerms.next();
  }
}
