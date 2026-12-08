package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198038 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,2,0,0,0,0,1 for x=0,1,2,3,4,5,6.
 * 6,2,0,0,0,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198038 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198038() {
    super(6, 2, 0, 0, 0, 0, 1);
  }
}
