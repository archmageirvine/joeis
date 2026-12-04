package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198054 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,1,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * 4,1,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198054 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198054() {
    super(4, 1, 2, 0, 2, 0, 2);
  }
}
