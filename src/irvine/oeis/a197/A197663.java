package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197663 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,3,5,1,5,0,0 for x=0,1,2,3,4,5,6.
 * 5,3,5,1,5,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197663 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197663() {
    super(5, 3, 5, 1, 5, 0, 0);
  }
}
