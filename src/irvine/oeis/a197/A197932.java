package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197932 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,4,2,2,1,0,2 for x=0,1,2,3,4,5,6.
 * 4,4,2,2,1,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197932 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197932() {
    super(4, 4, 2, 2, 1, 0, 2);
  }
}
