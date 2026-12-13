package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.CoordinationTorus;
import irvine.oeis.Sequence1;

/**
 * A322042 Maximum edge-distance of a point in the quotient graph E/nE from the origin (see A322041 for further information).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A322042 extends Sequence1 {

  private int mN;

  @Override
  public Z next() {
    final long[] row = CoordinationTorus.triangular(++mN);
    int d = row.length - 1;
    while (row[d] == 0) {
      --d;
    }
    return Z.valueOf(d);
  }
}
