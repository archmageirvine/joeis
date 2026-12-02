package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196078 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 0,3,2,1,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196078 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196078() {
    super(1, 1, 1, 0, 3, 2, 1, 4);
  }
}
