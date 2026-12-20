package irvine.oeis.a164;

import irvine.math.function.Functions;

/**
 * A164323 Numbers m such that m = prime(P) + phi(P), where P is the product of the digits of m.
 * @author Gregory Morse
 */
public class A164323 extends A164322 {

  /** Construct the sequence. */
  public A164323() {
    super(Functions.PHI);
  }
}
