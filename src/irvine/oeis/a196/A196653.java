package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196653 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,4,0,2,1 for x=0,1,2,3,4.
 * neighbors equal to 3,4,0,2,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196653 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196653() {
    super(1, 1, 1, 3, 4, 0, 2, 1);
  }
}
