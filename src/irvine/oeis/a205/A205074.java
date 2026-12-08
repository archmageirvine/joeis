package irvine.oeis.a205;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A205074 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,0,4,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 6,0,4,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A205074 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A205074() {
    super(6, 0, 4, 1, 1, 1, 1);
  }
}
