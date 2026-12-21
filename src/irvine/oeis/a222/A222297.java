package irvine.oeis.a222;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CollatzDiscoveries;
import irvine.oeis.Sequence1;

/**
 * A222297 Irregular triangle of numbers first appearing in the Collatz (3x+1) iteration of n.
 * @author Gregory Morse
 */
public class A222297 extends Sequence1 {

  private final CollatzDiscoveries mDiscoveries = new CollatzDiscoveries();
  private Iterator<Z> mTerms = Collections.emptyIterator();

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Z> terms = mDiscoveries.next();
      Collections.sort(terms);
      mTerms = terms.iterator();
    }
    return mTerms.next();
  }
}
