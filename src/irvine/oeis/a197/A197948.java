package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197948 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,2,0,0,2,0,0 for x=0,1,2,3,4,5,6.
 * 4,2,0,0,2,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197948 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197948() {
    super(4, 2, 0, 0, 2, 0, 0);
  }
}
