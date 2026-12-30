package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328624 Twisted variant of A276086 indexed by A328625.
 * @author Gregory Morse
 */
public class A328624 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328624() {
    super(0, new A328625(), x -> Functions.PRIMORIAL_BASE_EXP.z(x));
  }
}
