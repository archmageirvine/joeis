package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328627 Twisted variant of A276086 indexed by A328626.
 * @author Gregory Morse
 */
public class A328627 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328627() {
    super(0, new A328626(), x -> Functions.PRIMORIAL_BASE_EXP.z(x));
  }
}
