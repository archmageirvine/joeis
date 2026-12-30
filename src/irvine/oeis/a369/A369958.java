package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SmallPrimorialExpansion;

/**
 * A369958 Numbers k such that A003415(k)/gcd(k, A003415(k)) &gt;= A276086(k)/gcd(k, A276086(k)), where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A369958 extends SmallPrimorialExpansion {

  /** Construct the sequence. */
  public A369958() {
    super(true, (n, e) -> {
      final Z d = Functions.ARD.z(n);
      return d.divide(d.gcd(n)).compareTo(e.divide(e.gcd(n))) >= 0;
    });
  }
}
