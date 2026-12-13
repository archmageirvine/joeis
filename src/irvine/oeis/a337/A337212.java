package irvine.oeis.a337;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a351.A351889;

/**
 * A337212
 * @author Gregory Morse
 */
public class A337212 extends LambdaSequence {

  /** Construct the sequence. */
  public A337212() {
    super(1, n -> A351889.period(Math.toIntExact(n), 3));
  }
}
