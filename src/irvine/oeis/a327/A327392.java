package irvine.oeis.a327;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.Sequence1;

/**
 * A327392 Irregular triangle read by rows giving the connected components of the prime indices of n.
 * @author Gregory Morse
 */
public class A327392 extends Sequence1 {

  private long mN = 0;
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    while (!mRow.hasNext()) {
      mRow = HeinzComponents.components(++mN, 0).iterator();
    }
    return mRow.next();
  }
}
