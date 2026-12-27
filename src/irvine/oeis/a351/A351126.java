package irvine.oeis.a351;

import irvine.oeis.a195.A195199;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351126 a(n) = A195199(n) / n.
 * @author Gregory Morse
 */
public class A351126 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351126() {
    super(1, new A195199(), (n, v) -> v.divide(n.longValue()));
  }
}
