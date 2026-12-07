package irvine.oeis.a202;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A202759 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,1,2,0,2,2,0 for x=0,1,2,3,4,5,6.
 * 4,1,2,0,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A202759 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A202759() {
    super(4, 1, 2, 0, 2, 2, 0);
  }
}
