package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197934 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,4,0,2,0,0,0 for x=0,1,2,3,4,5,6.
 * 3,4,0,2,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197934 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197934() {
    super(3, 4, 0, 2, 0, 0, 0);
  }
}
