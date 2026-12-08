package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197968 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,5,0,2,2,1,0 for x=0,1,2,3,4,5,6.
 * 5,5,0,2,2,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197968 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197968() {
    super(5, 5, 0, 2, 2, 1, 0);
  }
}
