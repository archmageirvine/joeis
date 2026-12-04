package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197681 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,5,0,1,3,6,1 for x=0,1,2,3,4,5,6.
 * 3,5,0,1,3,6,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197681 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197681() {
    super(3, 5, 0, 1, 3, 6, 1);
  }
}
