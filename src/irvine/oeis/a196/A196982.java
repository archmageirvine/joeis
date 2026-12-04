package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196982 T(n,k) = Number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,2,1,0,4 for x=0,1,2,3,4.
 * vertical neighbors equal to 3,2,1,0,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196982 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196982() {
    super(1, 1, 1, 3, 2, 1);
  }
}
