package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207151 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,3,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * 6,3,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207151 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207151() {
    super(6, 3, 2, 0, 2, 0, 2);
  }
}
