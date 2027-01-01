package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.oeis.a123.A123193;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A130451 Number of divisors of A123193(n).
 * @author Gregory Morse
 */
public class A130451 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A130451() {
    super(1, new A123193(), n -> Functions.SIGMA0.z(n));
  }
}
