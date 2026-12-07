package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197650 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,3,4,6,0,2,6 for x=0,1,2,3,4,5,6.
 * 1,3,4,6,0,2,6 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197650 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197650() {
    super(1, 3, 4, 6, 0, 2, 6);
  }
}
