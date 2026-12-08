package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197874 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,2,2,4,2,2,0 for x=0,1,2,3,4,5,6.
 * 3,2,2,4,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197874 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197874() {
    super(3, 2, 2, 4, 2, 2, 0);
  }
}
