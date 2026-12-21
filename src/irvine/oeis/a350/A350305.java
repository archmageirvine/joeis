package irvine.oeis.a350;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350305 a(n) is the constant term in the expansion of Product_{k=1..n} (x^k + 1 + 1/x^k)^n.
 * @author Gregory Morse
 */
public class A350305 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350305() {
    super(k -> k, true);
  }
}
