package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210292 Half the number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having at most one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A210292 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210292() {
    super(new ArraySelector(1, new BlockConstraintArray(1, 2, 2, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3, 4), 1, n -> new int[] {n + 1, n + 1}), Z::divide2);
  }
}
