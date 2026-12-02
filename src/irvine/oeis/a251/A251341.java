package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251341 Number of (n+1)X(6+1) 0..3 arrays with every 2X2 subblock summing to a nonzero multiple of 3.
 * @author Gregory Morse
 */
public class A251341 extends ArraySelector {

  /** Construct the sequence. */
  public A251341() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SUM_MULTIPLE, false, 3), 1, n -> new int[] {n + 1, 7});
  }
}
