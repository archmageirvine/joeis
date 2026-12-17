package irvine.oeis.a183;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183780 Half the number of (n+1) X 8 binary arrays with no 2 X 2 subblock having exactly 2 ones.
 * @author Gregory Morse
 */
public class A183780 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A183780() {
    super(new ArraySelector(0, new BlockConstraintArray(1, 2, 2, 2, Rule.SUM, false, true, 0, 1, 3, 4), 1, n -> new int[] {n + 1, 8}), Z::divide2);
  }
}
