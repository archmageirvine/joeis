package irvine.oeis.a195;

import irvine.oeis.NeighborColorCountArray;

/**
 * A195978 T(n,k) = Number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 2,0,1,3,4 for x=0,1,2,3,4.
 * vertical neighbors equal to 2,0,1,3,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A195978 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A195978() {
    super(1, 1, 1, 2, 0, 1);
  }
}
