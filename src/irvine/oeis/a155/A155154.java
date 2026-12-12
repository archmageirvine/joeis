package irvine.oeis.a155;

import irvine.math.lattice.GridTriangleBoxes;
import irvine.oeis.LambdaSequence;

/**
 * A155154 Number of right triangles with nonnegative integer coordinates less than or equal to n and one corner at the origin.
 * @author Gregory Morse
 */
public class A155154 extends LambdaSequence {

  /** Construct the sequence. */
  public A155154() {
    super(0, GridTriangleBoxes::rightAtOrThroughOrigin);
  }
}
