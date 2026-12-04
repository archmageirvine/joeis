package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197793 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,2,0,2,2,0 for x=0,1,2,3,4,5,6.
 * 5,0,2,0,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197793 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197793() {
    super(5, 0, 2, 0, 2, 2, 0);
  }
}
