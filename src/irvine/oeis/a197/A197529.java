package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197529 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,4,1,0,1 for x=0,1,2,3,4.
 * neighbors equal to 4,4,1,0,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197529 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197529() {
    super(1, 1, 1, 4, 4, 1, 0, 1);
  }
}
