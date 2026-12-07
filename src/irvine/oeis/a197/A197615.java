package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197615 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,5,0,1,4,0,3 for x=0,1,2,3,4,5,6.
 * 1,5,0,1,4,0,3 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197615 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197615() {
    super(1, 5, 0, 1, 4, 0, 3);
  }
}
