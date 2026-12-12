package irvine.oeis.a345;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A345764 Number the tiles of a regular hexagonal tiling from 0 in a spiral. Consider perpendicular axes, X and Y, through the center of tile 0, one of which passes through the center of tile 1. Define a set of equivalence classes of tiles with respect to reflections about X and Y. a(n) is the smallest number of a tile in the same equivalence class as tile n.
 * @author Gregory Morse
 */
public class A345764 extends LambdaSequence {

  /** Construct the sequence. */
  public A345764() {
    super(n -> {
      final Point p = EisensteinSpiral.point(n);
      final long x = p.x();
      final long y = p.y();
      return Z.valueOf(Math.min(Math.min(n, EisensteinSpiralGeometry.index(x - y, -y)),
        Math.min(EisensteinSpiralGeometry.index(y - x, y), EisensteinSpiralGeometry.index(-x, -y))));
    });
  }
}
