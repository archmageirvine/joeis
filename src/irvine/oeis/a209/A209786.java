package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209786 Half the number of (n+1)X8 0..3 arrays with every 2X2 subblock having exactly one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A209786 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A209786() {
    super(new ArraySelector(1, new BlockConstraintArray(1, 2, 2, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3), 1, n -> new int[] {n + 1, 8}), Z::divide2);
  }
}
