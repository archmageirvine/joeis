package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197950 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,3,2,2,2,0,2 for x=0,1,2,3,4,5,6.
 * 6,3,2,2,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197950 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197950() {
    super(true, 6, 3, 2, 2, 2, 0, 2);
  }
}
