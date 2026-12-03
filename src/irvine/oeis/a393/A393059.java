package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A393059 a(n) = LCM_{d|n, d&lt;n} A276086(d), where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A393059 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A393059() {
    super(1, new A393063(), Functions.PRIMORIAL_BASE_EXP::z);
  }
}
