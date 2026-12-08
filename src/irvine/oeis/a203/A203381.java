package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203381 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,0,0,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 3,0,0,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203381 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203381() {
    super(3, 0, 0, 1, 1, 1, 1);
  }
}
