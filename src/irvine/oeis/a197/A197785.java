package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197785 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,6,1,0,0,0,1 for x=0,1,2,3,4,5,6.
 * 2,6,1,0,0,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197785 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197785() {
    super(2, 6, 1, 0, 0, 0, 1);
  }
}
