package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210268 Half the number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock having two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210268 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210268() {
    super(new ArraySelector(1, new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 2, 3), 1, n -> new int[] {n + 1, n + 1}), Z::divide2);
  }
}
