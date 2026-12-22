package irvine.oeis.a369;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369345 a(n) is the constant term in expansion of Product_{k=1..n} (x^(k^3) + 1 + 1/x^(k^3)).
 * @author Gregory Morse
 */
public class A369345 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369345() {
    super(k -> Math.multiplyExact(Math.multiplyExact(k, k), k), 1, true);
  }
}
