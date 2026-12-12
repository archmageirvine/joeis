package irvine.oeis.a274;

import java.util.BitSet;
import java.util.HashMap;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A274820 Spiral constructed on the nodes of the infinite triangular net in which each term is the least nonnegative integer such that no diagonal contains a repeated term.
 * @author Gregory Morse
 */
public class A274820 extends Sequence0 {

  private final HashMap<Long, BitSet> mX = new HashMap<>();
  private final HashMap<Long, BitSet> mY = new HashMap<>();
  private final HashMap<Long, BitSet> mDiagonal = new HashMap<>();
  private long mN = -1;

  @Override
  public Z next() {
    final Point p = EisensteinSpiral.point(++mN);
    final BitSet x = mX.computeIfAbsent(p.x(), k -> new BitSet());
    final BitSet y = mY.computeIfAbsent(p.y(), k -> new BitSet());
    final BitSet diagonal = mDiagonal.computeIfAbsent(p.x() - p.y(), k -> new BitSet());
    final BitSet used = (BitSet) x.clone();
    used.or(y);
    used.or(diagonal);
    final int value = used.nextClearBit(0);
    x.set(value);
    y.set(value);
    diagonal.set(value);
    return Z.valueOf(value);
  }
}
