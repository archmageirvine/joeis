package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207160 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,0,1,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 3,0,1,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207160 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207160() {
    super(3, 0, 1, 1, 1, 1, 1);
  }
}
