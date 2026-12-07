package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198025 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,0,1,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 2,0,1,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198025 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198025() {
    super(2, 0, 1, 1, 1, 1, 1);
  }
}
