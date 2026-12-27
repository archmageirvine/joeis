package irvine.oeis.a323;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.ToroidalArrayCounts;

/**
 * A323870 Number of toroidal necklaces of size n whose entries cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A323870 extends LambdaSequence {

  /** Construct the sequence. */
  public A323870() {
    super(1, n -> ToroidalArrayCounts.normalized(Math.toIntExact(n), false, true));
  }
}
