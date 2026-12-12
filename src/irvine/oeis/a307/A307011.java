package irvine.oeis.a307;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307011 First coordinate in a redundant hexagonal coordinate system of the points of a counterclockwise spiral on a hexagonal grid. Second and third coordinates are given in A307012 and A345978.
 * @author Gregory Morse
 */
public class A307011 extends LambdaSequence {

  /** Construct the sequence. */
  public A307011() {
    super(n -> {
      final Point p = EisensteinSpiral.point(n);
      return Z.valueOf(p.x() - p.y());
    });
  }
}
