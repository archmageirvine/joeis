package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.oeis.a360.A360519;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A361119 a(n) is the least prime factor of A360519(n) with a(1) = 1.
 * @author Gregory Morse
 */
public class A361119 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A361119() {
    super(1, new A360519(), Functions.LPF::z);
  }
}
