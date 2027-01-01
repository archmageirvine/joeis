package irvine.oeis.a358;

import irvine.math.function.Functions;

/**
 * A358902 Number of integer compositions of n whose parts have weakly decreasing numbers of distinct prime factors (A001221).
 * @author Gregory Morse
 */
public class A358902 extends A358335 {

  /** Construct the sequence. */
  public A358902() {
    super(Functions.OMEGA, false);
  }
}
