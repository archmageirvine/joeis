package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;

/**
 * A197782 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,2,1,1,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197782 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A197782() {
    super(1, 1, 1, 3, 2, 1, 1, 1);
  }
}
