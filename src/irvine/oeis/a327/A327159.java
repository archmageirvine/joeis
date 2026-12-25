package irvine.oeis.a327;

import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A327159 Size of the cycle containing n in the map x -&gt; usigma(x)-x or 0 if n is not a member of any finite cycle. Here usigma is the sum of unitary divisors of n (A034448).
 * @author Gregory Morse
 */
public class A327159 extends UnitaryDivisorOrbit {

  /** Construct the sequence. */
  public A327159() {
    super(Mode.START_CYCLE);
  }
}
