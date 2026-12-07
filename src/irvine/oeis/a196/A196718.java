package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196718 T(n,k) = Number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,0,2,1,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196718 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196718() {
    super(1, 1, 1, 4, 0, 2, 1, 3);
  }
}
