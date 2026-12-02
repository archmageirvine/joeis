package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197079 T(n,k) = Number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,1,2,4,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197079 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197079() {
    super(1, 1, 1, 3, 1, 2, 4, 0);
  }
}
