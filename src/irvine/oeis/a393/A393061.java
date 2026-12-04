package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A393061 a(n) = LCM_{d|n} A276086(d), where LCM is the least common multiple, and A276086 is the primorial base exp-function.
 * exp-function.
 * @author Gregory Morse
 */
public class A393061 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A393061() {
    super(1, new A393062(), Functions.PRIMORIAL_BASE_EXP::z);
  }
}
