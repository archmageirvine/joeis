package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A350881 a(n) is the constant term in expansion of Product_{k=1..n} (x^prime(k) + 1/x^prime(k))^2.
 * @author Gregory Morse
 */
public class A350881 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A350881() {
    super(k -> Functions.PRIME.i(k), 2, false);
  }
}
