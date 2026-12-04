package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197857 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,1,2,2,3,2,0 for x=0,1,2,3,4,5,6.
 * 4,1,2,2,3,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197857 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197857() {
    super(4, 1, 2, 2, 3, 2, 0);
  }
}
