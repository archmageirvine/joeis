package irvine.oeis.a202;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A202972 Number of n X n 0..1 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A202972 extends LambdaSequence {

  /** Construct the sequence. */
  public A202972() {
    super(1, n -> new OrderedNeighborArray(1, Rule.TWO_ORTHOGONAL).matrixElement(n, n));
  }
}
