package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A322793 Proper powers of primorial numbers.
 * @author Gregory Morse
 */
public class A322793 extends TwoParameterFormSequence {
  /** Construct the sequence. */
  public A322793() {
    super(1, 1, 2, (k, m) -> Functions.PRIMORIAL_COUNT.z(k).pow(m));
  }
}
