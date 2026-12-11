package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A320921 Number of connected graphical partitions of 2n.
 * @author Gregory Morse
 */
public class A320921 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // At most n+1 vertices can be connected by n edges; each degree is at most n.
    final IntegerPartition partitions = new IntegerPartition(2 * mN, mN);
    Z total = Z.ZERO;
    int[] degrees;
    while ((degrees = partitions.next()) != null) {
      if (degrees.length <= mN + 1 && degrees[0] < degrees.length
          && GraphicalPartition.matches(degrees, Kind.SIMPLE)) {
        total = total.add(1);
      }
    }
    return total;
  }
}
