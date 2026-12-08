package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196210 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 2,0,3,4,1 for x=0,1,2,3,4.
 * neighbors equal to 2,0,3,4,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196210 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196210() {
    super(1, 1, 1, 2, 0, 3, 4, 1);
  }
}
