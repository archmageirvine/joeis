package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196601 T(n,k) = Number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 1,2,4,0,3 for x=0,1,2,3,4.
 * vertical neighbors equal to 1,2,4,0,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196601 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196601() {
    super(1, 1, 1, 1, 2, 4, 0, 3);
  }
}
