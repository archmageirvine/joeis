package irvine.oeis.a328;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328818 2 * x-coordinate of the points of a counterclockwise spiral on an hexagonal grid.
 * @author Gregory Morse
 */
public class A328818 extends LambdaSequence {

  /** Construct the sequence. */
  public A328818() {
    super(n -> {
      final Point p = EisensteinSpiral.point(n);
      return Z.valueOf(2 * p.x() - p.y());
    });
  }
}
