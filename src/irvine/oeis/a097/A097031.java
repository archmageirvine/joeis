package irvine.oeis.a097;

import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A097031 Length of terminal cycle if unitary-proper-divisor-sum function f(x) = A063919(x) is iterated and the initial value is n.
 * @author Gregory Morse
 */
public class A097031 extends UnitaryDivisorOrbit {

  /** Construct the sequence. */
  public A097031() {
    super(Mode.CYCLE_WITH_ONE);
  }
}
