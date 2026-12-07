package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198021 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,1,2,1,2,2,0 for x=0,1,2,3,4,5,6.
 * 5,1,2,1,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198021 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198021() {
    super(5, 1, 2, 1, 2, 2, 0);
  }
}
