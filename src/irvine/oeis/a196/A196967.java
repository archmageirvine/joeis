package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196967 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,1,2,0,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196967 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196967() {
    super(1, 1, 1, 4, 1, 2, 0, 3);
  }
}
