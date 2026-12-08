package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197648 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,2,2,0,2 for x=0,1,2,3,4.
 * neighbors equal to 4,2,2,0,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197648 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197648() {
    super(1, 1, 1, 4, 2, 2, 0, 2);
  }
}
