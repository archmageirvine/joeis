package irvine.oeis.a198;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A198007 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,3,0,1,2 for x=0,1,2,3,4.
 * neighbors equal to 3,3,0,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A198007 extends LambdaSequence {

  /** Construct the sequence. */
  public A198007() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 3, 0, 1, 2)::square);
  }
}
