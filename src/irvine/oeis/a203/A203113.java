package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203113 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,1,2,1,2,0,2 for x=0,1,2,3,4,5,6.
 * 3,1,2,1,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203113 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203113() {
    super(3, 1, 2, 1, 2, 0, 2);
  }
}
