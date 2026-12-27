package irvine.oeis.a308;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.GreedySpiralWalk;
import irvine.oeis.a305.A305575;

/**
 * A308080 Index positions of the points with integer coordinates with primary sorting by radius and secondary sorting by polar angle in the counterclockwise square spiral described by A174344 and A274923.
 * @author Gregory Morse
 */
public class A308080 extends A305575 {

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(GreedySpiralWalk.number(Lattices.Z2, Lattices.Z2.toPoint(x, y)));
  }
}
