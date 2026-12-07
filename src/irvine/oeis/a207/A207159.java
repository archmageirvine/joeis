package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207159 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,0,3,0,1,1,1 for x=0,1,2,3,4,5,6.
 * 6,0,3,0,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207159 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207159() {
    super(6, 0, 3, 0, 1, 1, 1);
  }
}
