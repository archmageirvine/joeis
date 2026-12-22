package irvine.oeis.a350;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350283 a(n) is the constant term in the expansion of Product_{k=1..n} (x^k + 1/x^k)^k.
 * @author Gregory Morse
 */
public class A350283 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350283() {
    super(k -> k, k -> k, false);
  }
}
