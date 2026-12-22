package irvine.oeis.a369;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369386 a(n) is the constant term in expansion of Product_{k=1..n} (x^(2*k-1) + 1/x^(2*k-1))^2.
 * @author Gregory Morse
 */
public class A369386 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369386() {
    super(k -> 2 * k - 1, 2, false);
  }
}
