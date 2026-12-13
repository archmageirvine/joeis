package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203499
 * @author Gregory Morse
 */
public class A203499 extends ArraySelector {

  /** Construct the sequence. */
  public A203499() {
    super(1, new OrderedNeighborArray(6, Rule.NW_E_S), 1, n -> new int[] {n, n});
  }
}
