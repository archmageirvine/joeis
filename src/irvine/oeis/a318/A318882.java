package irvine.oeis.a318;

import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A318882 Total length of transient and terminal cycle if unitary-proper-divisor-sum function f(x) = A063919(x) is iterated and the initial value is n. Number of distinct terms in iteration list.
 * @author Gregory Morse
 */
public class A318882 extends UnitaryDivisorOrbit {

  /** Construct the sequence. */
  public A318882() {
    super(Mode.TOTAL_WITH_ONE);
  }
}
