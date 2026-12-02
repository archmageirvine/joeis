package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197047 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,2,0,1,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197047 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197047() {
    super(1, 1, 1, 4, 2, 0, 1, 3);
  }
}
