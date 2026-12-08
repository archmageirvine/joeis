package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197901 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,0,2,1,1,0,0 for x=0,1,2,3,4,5,6.
 * 3,0,2,1,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197901 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197901() {
    super(3, 0, 2, 1, 1, 0, 0);
  }
}
