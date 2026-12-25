package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.oeis.PrependSequence;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A100778 Integer powers of primorial numbers.
 * @author Gregory Morse
 */
public class A100778 extends PrependSequence {
  /** Construct the sequence. */
  public A100778() {
    super(1, new TwoParameterFormSequence(1, 1, 1, (k, m) -> Functions.PRIMORIAL_COUNT.z(k).pow(m)), 1);
  }
}
