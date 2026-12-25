package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A325374 Numbers with adjusted frequency depth 3 whose prime indices cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325374 extends TwoParameterFormSequence {
  /** Construct the sequence. */
  public A325374() {
    super(1, 2, 1, (k, m) -> Functions.PRIMORIAL_COUNT.z(k).pow(m));
  }
}
