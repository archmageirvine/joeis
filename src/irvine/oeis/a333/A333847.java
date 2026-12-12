package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.a028.A028982;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333847 a(n) = A063514(A028982(n)).
 * @author Gregory Morse
 */
public class A333847 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333847() {
    super(1, new A028982(), n -> Functions.SIGMA1.z(n).mod(Functions.PHI.z(n)));
  }
}
