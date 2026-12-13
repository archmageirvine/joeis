package irvine.oeis.a307;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307013 Third coordinate (asymmetric variant) in a redundant hexagonal coordinate system of the points of a counterclockwise spiral on a hexagonal grid. First and second coordinates are given in A307011 and A307012.
 * @author Gregory Morse
 */
public class A307013 extends LambdaSequence {

  /** Construct the sequence. */
  public A307013() {
    super(n -> Z.valueOf(EisensteinSpiral.point(n).x()));
  }
}
