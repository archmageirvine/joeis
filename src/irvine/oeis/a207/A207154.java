package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207154 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,0,0,1,1,1 for x=0,1,2,3,4,5,6.
 * 4,0,0,0,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207154 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207154() {
    super(4, 0, 0, 0, 1, 1, 1);
  }
}
