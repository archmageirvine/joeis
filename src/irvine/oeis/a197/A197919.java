package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197919 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,5,0,0,3,1,0 for x=0,1,2,3,4,5,6.
 * 4,5,0,0,3,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197919 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197919() {
    super(true, 4, 5, 0, 0, 3, 1, 0);
  }
}
