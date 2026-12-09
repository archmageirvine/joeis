package irvine.oeis.a197;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A197236 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,3,2,1,2 for x=0,1,2,3,4.
 * neighbors equal to 4,3,2,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197236 extends LambdaSequence {

  /** Construct the sequence. */
  public A197236() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 2, 1, 2)::square);
  }
}
