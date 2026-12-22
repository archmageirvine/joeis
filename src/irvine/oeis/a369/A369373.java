package irvine.oeis.a369;

import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369373 a(n) is the constant term in expansion of Product_{k=1..n} (x^k + 1 + 1/x^k)^4.
 * @author Gregory Morse
 */
public class A369373 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369373() {
    super(k -> k, 4, true);
  }
}
