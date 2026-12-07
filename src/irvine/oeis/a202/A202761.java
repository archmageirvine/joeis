package irvine.oeis.a202;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A202761 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,0,1,2,0,0 for x=0,1,2,3,4,5,6.
 * 4,0,0,1,2,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A202761 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A202761() {
    super(4, 0, 0, 1, 2, 0, 0);
  }
}
