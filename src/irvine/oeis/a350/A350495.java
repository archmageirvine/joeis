package irvine.oeis.a350;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350495 a(n) is the constant term in expansion of Product_{k=1..n} (x^(k^2) + 1/x^(k^2))^2.
 * @author Gregory Morse
 */
public class A350495 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350495() {
    super(k -> Math.multiplyExact(k, k), 2, false);
  }
}
