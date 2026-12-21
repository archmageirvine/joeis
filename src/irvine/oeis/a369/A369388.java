package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369388 a(n) is the constant term in expansion of Product_{k=1..n} (x^prime(k) + 1 + 1/x^prime(k))^2.
 * @author Gregory Morse
 */
public class A369388 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369388() {
    super(k -> Functions.PRIME.i(k), 2, true);
  }
}
