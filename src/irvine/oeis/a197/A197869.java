package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197869 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,4,0,1,1,0,0 for x=0,1,2,3,4,5,6.
 * 1,4,0,1,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197869 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197869() {
    super(1, 4, 0, 1, 1, 0, 0);
  }
}
