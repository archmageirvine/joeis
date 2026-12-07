package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203214 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,2,0,2,0,1 for x=0,1,2,3,4,5,6.
 * 4,0,2,0,2,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203214 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203214() {
    super(4, 0, 2, 0, 2, 0, 1);
  }
}
