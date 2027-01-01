package irvine.oeis.a358;

import irvine.math.function.Functions;

/**
 * A358911 Number of integer compositions of n whose parts all have the same number of prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A358911 extends A358335 {

  /** Construct the sequence. */
  public A358911() {
    super(Functions.BIG_OMEGA, true);
  }
}
