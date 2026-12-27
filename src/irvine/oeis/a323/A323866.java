package irvine.oeis.a323;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.ToroidalArrayCounts;

/**
 * A323866 Number of aperiodic toroidal necklaces of positive integers summing to n.
 * @author Gregory Morse
 */
public class A323866 extends LambdaSequence {

  /** Construct the sequence. */
  public A323866() {
    super(0, n -> ToroidalArrayCounts.positive(Math.toIntExact(n), true, true));
  }
}
