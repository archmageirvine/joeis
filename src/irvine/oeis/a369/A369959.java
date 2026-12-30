package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SmallPrimorialExpansion;

/**
 * A369959 Numbers k such that A003415(k) &gt;= A276086(k) and gcd(k, A003415(k)) = gcd(k, A276086(k)), where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A369959 extends SmallPrimorialExpansion {

  /** Construct the sequence. */
  public A369959() {
    super(false, (n, e) -> {
      final Z d = Functions.ARD.z(n);
      return d.compareTo(e) >= 0 && d.gcd(n).equals(e.gcd(n));
    });
  }
}
