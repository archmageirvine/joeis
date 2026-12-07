package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197912 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,2,1,0,2,2 for x=0,1,2,3,4,5,6.
 * 5,0,2,1,0,2,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197912 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197912() {
    super(5, 0, 2, 1, 0, 2, 2);
  }
}
