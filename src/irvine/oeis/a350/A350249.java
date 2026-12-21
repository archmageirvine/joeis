package irvine.oeis.a350;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350249 a(n) is the constant term in expansion of Product_{k=1..n} (x^(k^2) + 1 + 1/x^(k^2)).
 * @author Gregory Morse
 */
public class A350249 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350249() {
    super(k -> Math.multiplyExact(k, k), 1, true);
  }
}
