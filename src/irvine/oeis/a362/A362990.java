package irvine.oeis.a362;

import irvine.oeis.a363.A363154;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A362990 Row sums of A363154.
 * @author Gregory Morse
 */
public class A362990 extends RowSumSequence {

  /** Construct the sequence. */
  public A362990() {
    super(0, new A363154());
  }
}
