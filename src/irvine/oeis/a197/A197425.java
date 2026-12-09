package irvine.oeis.a197;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A197425 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,0,1,1,1 for x=0,1,2,3,4.
 * neighbors equal to 4,0,1,1,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197425 extends LambdaSequence {

  /** Construct the sequence. */
  public A197425() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 0, 1, 1, 1)::square);
  }
}
