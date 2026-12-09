package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197242 T(n,k) = number of n X k 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,3,2,1,2 for x=0,1,2,3,4.
 * vertical neighbors equal to 4,3,2,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197242 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197242() {
    super(1, 1, 1, 4, 3, 2, 1, 2);
  }
}
