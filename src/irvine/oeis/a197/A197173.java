package irvine.oeis.a197;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A197173 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 2,2,1,0,0 for x=0,1,2,3,4.
 * neighbors equal to 2,2,1,0,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197173 extends LambdaSequence {

  /** Construct the sequence. */
  public A197173() {
    super(1, new NeighborColorCountArray(1, 1, 1, 2, 2, 1, 0, 0)::square);
  }
}
