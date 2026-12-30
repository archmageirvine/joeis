package irvine.oeis.a360;

import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a065.A065361;

/**
 * A360415 a(n) is the greatest number k not yet in the sequence such that A065361(n) = A065361(k).
 * @author Gregory Morse
 */
public class A360415 extends Sequence0 {

  private final A065361 mValues = new A065361();
  private final A360413 mTable = new A360413();
  private long mN = -1;

  @Override
  public Z next() {
    final List<Z> row = mTable.representations(mValues.next().intValueExact());
    return row.get(row.size() - 1 - Collections.binarySearch(row, Z.valueOf(++mN)));
  }
}
