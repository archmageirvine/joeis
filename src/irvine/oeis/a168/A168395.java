package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.oeis.a072.A072569;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168395 Moebius function of odd interprimes (A072569).
 * @author Gregory Morse
 */
public class A168395 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168395() {
    super(1, new A072569(), n -> Functions.MOBIUS.z(n));
  }
}
