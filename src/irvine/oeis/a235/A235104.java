package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235104 Number of (n+1) X (5+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 4, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235104 extends ArraySelector {

  /** Construct the sequence. */
  public A235104() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.STRESS, true, 4), 1, n -> new int[] {n + 1, 6});
  }
}
