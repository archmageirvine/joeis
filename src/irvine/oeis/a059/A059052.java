package irvine.oeis.a059;

import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A059052 Number of n-element unlabeled ordered T_0-antichains; T_1-hypergraphs (with empty hyperedge but without multiple hyperedges) on n labeled nodes.
 * @author Gregory Morse
 */
public class A059052 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Map.Entry<Integer, Z> e : A059048.weights(++mN).entrySet()) {
      sum = sum.add(e.getValue().shiftLeft(e.getKey()));
    }
    return sum;
  }
}
