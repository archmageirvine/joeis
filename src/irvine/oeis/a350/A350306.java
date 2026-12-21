package irvine.oeis.a350;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350306 a(n) is the constant term in the expansion of Product_{k=1..n} (x^k + 1 + 1/x^k)^k.
 * @author Gregory Morse
 */
public class A350306 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350306() {
    super(k -> k, k -> k, true);
  }
}
