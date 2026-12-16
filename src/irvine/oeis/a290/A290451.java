package irvine.oeis.a290;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.InradiusTriangles;
import irvine.oeis.Sequence1;

/**
 * A290451 Irregular triangle read by rows: row n (n&gt;=1) lists the distinct areas of integer-sided triangles whose area equals n times their perimeter.
 * @author Gregory Morse
 */
public class A290451 extends Sequence1 {

  private int mN = 0;
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = InradiusTriangles.areas(++mN).iterator();
    }
    return mRow.next();
  }
}
