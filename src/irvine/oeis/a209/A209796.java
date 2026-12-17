package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A209796 T(n,k)=Half the number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having exactly one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A209796 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A209796() {
    super(new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3), Z::divide2);
  }
}
