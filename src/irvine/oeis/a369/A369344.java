package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369344 a(n) is the constant term in expansion of Product_{k=1..n} (x^(k*(k+1)/2) + 1 + 1/x^(k*(k+1)/2)).
 * @author Gregory Morse
 */
public class A369344 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369344() {
    super(k -> Functions.TRIANGULAR.i(k), 1, true);
  }
}
