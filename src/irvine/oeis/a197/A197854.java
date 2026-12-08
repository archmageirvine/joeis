package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197854 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,4,3,1,1,1,0 for x=0,1,2,3,4,5,6.
 * 2,4,3,1,1,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197854 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197854() {
    super(true, 2, 4, 3, 1, 1, 1, 0);
  }
}
