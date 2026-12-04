package irvine.oeis.a195;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A195899 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,0,1,0,0,0,0 for x=0,1,2,3,4,5,6.
 * 2,0,1,0,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A195899 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A195899() {
    super(2, 0, 1, 0, 0, 0, 0);
  }
}
