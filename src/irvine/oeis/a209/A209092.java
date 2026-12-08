package irvine.oeis.a209;

import irvine.oeis.ShiftedTripleGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209092 T(n,k)=Number of nXk 0..3 arrays avoiding the pattern z z+1 z horizontally and z z-1 z vertically.
 * @author Gregory Morse
 */
public class A209092 extends LambdaArray {

  /** Construct the sequence. */
  public A209092() {
    super(1, 1, 1, -1, new ShiftedTripleGrid(4, false)::rectangle);
  }
}
