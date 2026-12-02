package irvine.oeis.a198;

import irvine.oeis.NeighborColorCountArray;

/**
 * A198155 T(n,k)=Number of nXk 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,3,0,1,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A198155 extends NeighborColorCountArray {

  /** Construct the sequence. */
  public A198155() {
    super(1, 1, 1, 4, 3, 0, 1, 1);
  }
}
