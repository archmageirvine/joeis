package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.oeis.a360.A360519;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A361120 a(n) is the greatest prime factor of A360519(n) with a(1) = 1.
 * @author Gregory Morse
 */
public class A361120 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A361120() {
    super(1, new A360519(), Functions.GPF::z);
  }
}
