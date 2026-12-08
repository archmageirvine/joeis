package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207163 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,5,0,2,0,0,0 for x=0,1,2,3,4,5,6.
 * 3,5,0,2,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207163 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207163() {
    super(true, 3, 5, 0, 2, 0, 0, 0);
  }
}
