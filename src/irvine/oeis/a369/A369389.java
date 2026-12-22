package irvine.oeis.a369;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369389 a(n) is the constant term in expansion of Product_{k=1..n} (x^(k^2) + 1 + 1/x^(k^2))^2.
 * @author Gregory Morse
 */
public class A369389 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369389() {
    super(k -> Math.multiplyExact(k, k), 2, true);
  }
}
