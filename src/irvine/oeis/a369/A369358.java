package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.gf.SymmetricProductConstantTerm;

/**
 * A369358 a(n) is the constant term in expansion of Product_{k=1..n} (x^(k^4) + 1 + 1/x^(k^4)).
 * @author Gregory Morse
 */
public class A369358 extends SymmetricProductConstantTerm {

  /** Construct the sequence. */
  public A369358() {
    super(k -> Z.valueOf(k).pow(4).intValueExact(), 1, true);
  }
}
