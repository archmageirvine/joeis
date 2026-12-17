package irvine.oeis.a183;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183781 Half the number of (n+1) X 9 binary arrays with no 2 X 2 subblock having exactly 2 ones.
 * @author Gregory Morse
 */
public class A183781 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A183781() {
    super(new ArraySelector(0, new BlockConstraintArray(1, 2, 2, 2, Rule.SUM, false, true, 0, 1, 3, 4), 1, n -> new int[] {n + 1, 9}), Z::divide2);
  }
}
