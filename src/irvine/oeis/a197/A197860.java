package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197860 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 0,3,2,1,1,2,1 for x=0,1,2,3,4,5,6.
 * 0,3,2,1,1,2,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197860 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197860() {
    super(0, 3, 2, 1, 1, 2, 1);
  }
}
