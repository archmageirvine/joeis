package irvine.oeis.a205;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A205082 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,3,2,1,2,0,0 for x=0,1,2,3,4,5,6.
 * 1,3,2,1,2,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A205082 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A205082() {
    super(1, 3, 2, 1, 2, 0, 0);
  }
}
