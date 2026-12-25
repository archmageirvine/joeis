package irvine.oeis.a097;

import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A097032 Total length of transient and terminal cycle if unitary-proper-divisor-sum function f(x) = A034460(x) is iterated and the initial value is n. Number of distinct terms in iteration list, including also the terminal 0 in the count if the iteration doesn't end in a cycle.
 * @author Gregory Morse
 */
public class A097032 extends UnitaryDivisorOrbit {

  /** Construct the sequence. */
  public A097032() {
    super(Mode.TOTAL_WITH_ZERO);
  }
}
