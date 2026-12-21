package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350880 a(n) is the constant term in expansion of Product_{k=1..n} (x^prime(k) + 1 + 1/x^prime(k)).
 * @author Gregory Morse
 */
public class A350880 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350880() {
    super(k -> Functions.PRIME.i(k), 1, true);
  }
}
