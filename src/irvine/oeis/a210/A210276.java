package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A210276 T(n,k)=Half the number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210276 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210276() {
    super(new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 2, 3), Z::divide2);
  }
}
