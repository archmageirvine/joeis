package irvine.oeis.a168;

import irvine.oeis.a000.A000182;
import irvine.oeis.gf.IndividuallyScaledExponential;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168402 E.g.f.: Sum_{n&gt;=0} tanh(2^n*x)^n/n!.
 * @author Gregory Morse
 */
public class A168402 extends IndividuallyScaledExponential {

  /** Construct the sequence. */
  public A168402() {
    super(new SimpleTransformSequence(0, new A000182(), (k, t) -> (k & 1) == 0 ? t : t.negate()));
  }
}
