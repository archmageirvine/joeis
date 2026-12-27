package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.a005.A005043;
import irvine.oeis.transform.BinomialTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A397419 a(n) = Sum_{j=0..n} binomial(n, j) * A005043(j)^2.
 * @author Gregory Morse
 */
public class A397419 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A397419() {
    super(0, new SimpleTransformSequence(new A005043(), Z::square), 0);
  }
}
