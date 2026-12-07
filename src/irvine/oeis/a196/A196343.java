package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;

/**
 * A196343 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 1,4,0,2,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196343 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A196343() {
    super(1, 1, 1, 1, 4, 0, 2, 3);
  }
}
