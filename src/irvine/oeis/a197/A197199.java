package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197199 T(n,k) = Number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,1,3,2,0 for x=0,1,2,3,4.
 * vertical neighbors equal to 4,1,3,2,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197199 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197199() {
    super(1, 1, 1, 4, 1, 3, 2, 0);
  }
}
