package irvine.oeis.a197;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborColorCountArray;

/**
 * A197161 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,2,1,4,0 for x=0,1,2,3,4.
 * neighbors equal to 3,2,1,4,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197161 extends LambdaSequence {

  /** Construct the sequence. */
  public A197161() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 2, 1, 4, 0)::square);
  }
}
