package irvine.oeis.a374;

import irvine.oeis.a375.A375516;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374983 a(n) is the numerator of Sum_{k = 1..n} 1 / (k*A374663(k)).
 * @author Gregory Morse
 */
public class A374983 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374983() {
    super(0, new A375516(), d -> d.subtract(1));
  }
}
