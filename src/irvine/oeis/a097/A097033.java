package irvine.oeis.a097;

import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A097033 Number of transient terms before either 0 or a finite cycle is reached when unitary-proper-divisor-sum-function f(x) = A034460(x) is iterated and the initial value is n.
 * @author Gregory Morse
 */
public class A097033 extends UnitaryDivisorOrbit {

  /** Construct the sequence. */
  public A097033() {
    super(Mode.TRANSIENT_WITH_ZERO);
  }
}
