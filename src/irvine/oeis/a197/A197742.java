package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197742 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,3,1,0,0,0,0 for x=0,1,2,3,4,5,6.
 * 2,3,1,0,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197742 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197742() {
    super(2, 3, 1, 0, 0, 0, 0);
  }
}
