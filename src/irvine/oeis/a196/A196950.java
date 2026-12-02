package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196950 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,1,0,2,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196950 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196950() {
    super(1, 1, 1, 4, 1, 0, 2, 3);
  }
}
