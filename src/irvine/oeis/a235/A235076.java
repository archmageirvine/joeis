package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235076 Number of (n+1) X (5+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 3, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235076 extends ArraySelector {

  /** Construct the sequence. */
  public A235076() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.STRESS, true, 3), 1, n -> new int[] {n + 1, 6});
  }
}
