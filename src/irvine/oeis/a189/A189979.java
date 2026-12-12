package irvine.oeis.a189;

import irvine.math.lattice.GridTriangleBoxes;
import irvine.oeis.LambdaSequence;

/**
 * A189979 Number of right triangles, distinct up to congruence, on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A189979 extends LambdaSequence {

  /** Construct the sequence. */
  public A189979() {
    super(1, GridTriangleBoxes::rightCongruences);
  }
}
