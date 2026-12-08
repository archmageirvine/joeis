package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207152 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,0,0,0,2,0,1 for x=0,1,2,3,4,5,6.
 * 6,0,0,0,2,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207152 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207152() {
    super(6, 0, 0, 0, 2, 0, 1);
  }
}
