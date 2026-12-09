package irvine.oeis.a251;

import irvine.oeis.BalancedBlockSupportArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251142 Number of (n+1) X (n+1) 0..2 arrays with every 2 X 2 subblock summing to 4 and no 2 X 2 subblock having exactly two nonzero entries.
 * exactly two nonzero entries.
 * @author Gregory Morse
 */
public class A251142 extends ArraySelector {

  /** Construct the sequence. */
  public A251142() {
    super(1, new BalancedBlockSupportArray(2), 1, n -> new int[] {n + 1, n + 1});
  }
}
