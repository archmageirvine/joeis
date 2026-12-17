package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A209951 T(n,k) is the half the number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock having at most one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A209951 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A209951() {
    super(new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3, 4), Z::divide2);
  }
}
