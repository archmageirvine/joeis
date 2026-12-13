package irvine.oeis.a345;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A345978 Third coordinate of the points of a counterclockwise spiral on a hexagonal grid in a symmetric redundant hexagonal coordinate system.
 * @author Gregory Morse
 */
public class A345978 extends LambdaSequence {

  /** Construct the sequence. */
  public A345978() {
    super(n -> Z.valueOf(-EisensteinSpiral.point(n).x()));
  }
}
