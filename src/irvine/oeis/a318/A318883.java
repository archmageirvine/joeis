package irvine.oeis.a318;

import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A318883 Number of transient terms if unitary-proper-divisor-sum-function f(x) = A063919(x) is iterated and the initial value is n.
 * @author Gregory Morse
 */
public class A318883 extends UnitaryDivisorOrbit {

  /** Construct the sequence. */
  public A318883() {
    super(Mode.TRANSIENT_WITH_ONE);
  }
}
