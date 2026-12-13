package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A202979
 * @author Gregory Morse
 */
public class A202979 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A202979() {
    super(1, Rule.TWO_ORTHOGONAL);
  }
}
