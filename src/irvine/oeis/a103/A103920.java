package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103920 Central numbers in triangle A103728.
 * @author Gregory Morse
 */
public class A103920 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103920() {
    super(2, new A000040().skip(), p -> A103728.coefficient(p, p.subtract(1).divide2().intValueExact()));
  }
}
