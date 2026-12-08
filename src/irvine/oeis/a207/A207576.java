package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207576 Number of n X n 0..3 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207576 extends LambdaSequence {

  /** Construct the sequence. */
  public A207576() {
    super(1, new ShiftedTripleGrid(4, true)::square);
  }
}
