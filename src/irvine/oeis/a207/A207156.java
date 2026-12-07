package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207156 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,1,0,0,1,1 for x=0,1,2,3,4,5,6.
 * 5,0,1,0,0,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207156 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207156() {
    super(5, 0, 1, 0, 0, 1, 1);
  }
}
