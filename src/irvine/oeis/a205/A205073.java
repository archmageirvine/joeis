package irvine.oeis.a205;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A205073 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,6,2,0,0,0,1 for x=0,1,2,3,4,5,6.
 * 6,6,2,0,0,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A205073 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A205073() {
    super(6, 6, 2, 0, 0, 0, 1);
  }
}
