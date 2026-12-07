package irvine.oeis.a202;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A202762 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,1,0,1,1,0,0 for x=0,1,2,3,4,5,6.
 * 4,1,0,1,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A202762 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A202762() {
    super(4, 1, 0, 1, 1, 0, 0);
  }
}
