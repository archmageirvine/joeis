package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198029 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,1,2,2,0,0,2 for x=0,1,2,3,4,5,6.
 * 6,1,2,2,0,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198029 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198029() {
    super(6, 1, 2, 2, 0, 0, 2);
  }
}
