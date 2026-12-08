package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197570 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,5,5,0,0,4,3 for x=0,1,2,3,4,5,6.
 * 1,5,5,0,0,4,3 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197570 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197570() {
    super(true, 1, 5, 5, 0, 0, 4, 3);
  }
}
