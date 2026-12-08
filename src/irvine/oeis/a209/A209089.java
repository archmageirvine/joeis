package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A209089 Number of nX5 0..3 arrays avoiding the pattern z z+1 z horizontally and z z-1 z vertically.
 * @author Gregory Morse
 */
public class A209089 extends LambdaSequence {

  /** Construct the sequence. */
  public A209089() {
    super(1, new ShiftedTripleGrid(4, false).column(5));
  }
}
