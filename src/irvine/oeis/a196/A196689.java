package irvine.oeis.a196;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A196689 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 2,1,3,0,4 for x=0,1,2,3,4.
 * neighbors equal to 2,1,3,0,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196689 extends LambdaSequence {

  /** Construct the sequence. */
  public A196689() {
    super(1, new NeighborColorCountArray(1, 1, 1, 2, 1, 3, 0, 4)::square);
  }
}
