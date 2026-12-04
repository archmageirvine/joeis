package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198004 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,3,0,1,2,0,0 for x=0,1,2,3,4,5,6.
 * 4,3,0,1,2,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198004 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198004() {
    super(4, 3, 0, 1, 2, 0, 0);
  }
}
