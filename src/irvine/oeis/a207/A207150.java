package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207150 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,1,0,1,1,0,0 for x=0,1,2,3,4,5,6.
 * 3,1,0,1,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207150 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207150() {
    super(3, 1, 0, 1, 1, 0, 0);
  }
}
