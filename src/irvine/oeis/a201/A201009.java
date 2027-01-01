package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A201009 Numbers m such that the set of distinct prime divisors of m is equal to the set of distinct prime divisors of the arithmetic derivative m'.
 * @author Gregory Morse
 */
public class A201009 extends FilterSequence {

  /** Construct the sequence. */
  public A201009() {
    // A prime of valuation one in n cannot divide its arithmetic derivative.
    super(1, new A001694(), n -> n.isOne() || Functions.RAD.z(n).equals(Functions.RAD.z(Functions.ARD.z(n))));
  }
}
