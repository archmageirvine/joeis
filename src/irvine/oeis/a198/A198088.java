package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198088 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,4,2,0,1,2,0 for x=0,1,2,3,4,5,6.
 * 4,4,2,0,1,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198088 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198088() {
    super(4, 4, 2, 0, 1, 2, 0);
  }
}
