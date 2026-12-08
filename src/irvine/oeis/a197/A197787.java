package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197787 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,6,1,0,0,0,1 for x=0,1,2,3,4,5,6.
 * 6,6,1,0,0,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197787 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197787() {
    super(true, 6, 6, 1, 0, 0, 0, 1);
  }
}
