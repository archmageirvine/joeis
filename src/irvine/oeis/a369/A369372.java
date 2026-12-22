package irvine.oeis.a369;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369372 a(n) is the constant term in expansion of Product_{k=1..n} (x^k + 1 + 1/x^k)^3.
 * @author Gregory Morse
 */
public class A369372 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369372() {
    super(k -> k, 3, true);
  }
}
