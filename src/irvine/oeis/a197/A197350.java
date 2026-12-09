package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197350 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,3,1,1,0 for x=0,1,2,3,4.
 * neighbors equal to 3,3,1,1,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197350 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197350() {
    super(1, 1, 1, 3, 3, 1, 1, 0);
  }
}
