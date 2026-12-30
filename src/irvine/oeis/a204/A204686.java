package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A204686 G.f.: A(x) = Sum_{n&gt;=0} x^n * A(x)^A006068(n) where A006068 forms the inverse permutation of the binary Gray code numbers (A003188).
 * @author Gregory Morse
 */
public class A204686 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A204686() {
    super((k, s) -> RING.pow(s, Functions.GRAY_DECODE.z(k)));
  }
}
