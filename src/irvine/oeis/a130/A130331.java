package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.oeis.a123.A123240;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A130331 Number of divisors of A123240(n).
 * @author Gregory Morse
 */
public class A130331 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A130331() {
    super(1, new A123240(), n -> Functions.SIGMA0.z(n));
  }
}
