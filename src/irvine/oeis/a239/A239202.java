package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.oeis.a003.A003277;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A239202 Multiplicative order of phi(n) modulo n when gcd(phi(n),n)=1.
 * @author Gregory Morse
 */
public class A239202 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A239202() {
    super(1, new A003277(), n -> Functions.ORDER.z(n, Functions.PHI.z(n)));
  }
}
