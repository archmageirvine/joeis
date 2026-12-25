package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A365308 Powers of primorials P(k)^m, k &gt; 1, m &gt; 1, where P(k) = A002110(k).
 * @author Gregory Morse
 */
public class A365308 extends TwoParameterFormSequence {
  /** Construct the sequence. */
  public A365308() {
    super(1, 2, 2, (k, m) -> Functions.PRIMORIAL_COUNT.z(k).pow(m));
  }
}
