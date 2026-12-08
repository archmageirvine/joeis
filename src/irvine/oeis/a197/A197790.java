package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197790 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,3,4,1,1,0,0 for x=0,1,2,3,4,5,6.
 * 2,3,4,1,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197790 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197790() {
    super(2, 3, 4, 1, 1, 0, 0);
  }
}
