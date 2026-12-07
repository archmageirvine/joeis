package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251377 Number of (n+1)X(4+1) 0..3 arrays with every 2X2 subblock summing to 5 6 or 7.
 * @author Gregory Morse
 */
public class A251377 extends ArraySelector {

  /** Construct the sequence. */
  public A251377() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SUM, false, 5, 6, 7), 1, n -> new int[] {n + 1, 5});
  }
}
