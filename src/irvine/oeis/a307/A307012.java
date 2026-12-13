package irvine.oeis.a307;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307012 Second coordinate in a redundant hexagonal coordinate system of the points of a counterclockwise spiral on a hexagonal grid. First and third coordinates are given in A307011 and A345978.
 * @author Gregory Morse
 */
public class A307012 extends LambdaSequence {

  /** Construct the sequence. */
  public A307012() {
    super(n -> Z.valueOf(EisensteinSpiral.point(n).y()));
  }
}
