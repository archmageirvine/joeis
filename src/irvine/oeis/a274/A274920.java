package irvine.oeis.a274;

import java.util.ArrayList;
import java.util.BitSet;

import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A274920 Spiral constructed on the nodes of the triangular net in which each new term is the least nonnegative integers distinct from its neighbors.
 * @author Gregory Morse
 */
public class A274920 extends Sequence0 {

  private final ArrayList<Integer> mValues = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mValues.size();
    final BitSet used = new BitSet(6);
    for (final long k : EisensteinSpiralGeometry.neighbors(n)) {
      if (k < n) {
        used.set(mValues.get((int) k));
      }
    }
    final int value = used.nextClearBit(0);
    mValues.add(value);
    return Z.valueOf(value);
  }
}
