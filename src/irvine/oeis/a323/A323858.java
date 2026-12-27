package irvine.oeis.a323;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.ToroidalArrayCounts;

/**
 * A323858 Number of toroidal necklaces of positive integers summing to n.
 * @author Gregory Morse
 */
public class A323858 extends LambdaSequence {

  /** Construct the sequence. */
  public A323858() {
    super(0, n -> ToroidalArrayCounts.positive(Math.toIntExact(n), false, true));
  }
}
