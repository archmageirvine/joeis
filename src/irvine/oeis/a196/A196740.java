package irvine.oeis.a196;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A196740 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 2,3,1,0,4 for x=0,1,2,3,4.
 * neighbors equal to 2,3,1,0,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196740 extends LambdaSequence {

  /** Construct the sequence. */
  public A196740() {
    super(1, new NeighborColorCountArray(1, 1, 1, 2, 3, 1, 0, 4)::square);
  }
}
