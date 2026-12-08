package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196646 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 1,3,4,0,2 for x=0,1,2,3,4.
 * neighbors equal to 1,3,4,0,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196646 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196646() {
    super(1, 1, 1, 1, 3, 4, 0, 2);
  }
}
