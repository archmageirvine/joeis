package irvine.oeis.a196;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A196803 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,2,3,0,1 for x=0,1,2,3,4.
 * neighbors equal to 4,2,3,0,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196803 extends LambdaSequence {

  /** Construct the sequence. */
  public A196803() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 2, 3, 0, 1)::square);
  }
}
