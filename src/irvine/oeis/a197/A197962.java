package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197962 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,1,2,0,1,0,2 for x=0,1,2,3,4,5,6.
 * 6,1,2,0,1,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197962 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197962() {
    super(6, 1, 2, 0, 1, 0, 2);
  }
}
