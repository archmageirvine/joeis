package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197992 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,3,2,1,0,0,0 for x=0,1,2,3,4,5,6.
 * 2,3,2,1,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197992 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197992() {
    super(2, 3, 2, 1, 0, 0, 0);
  }
}
