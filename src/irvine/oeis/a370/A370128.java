package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SmallPrimorialExpansion;

/**
 * A370128 Numbers k such that (A276086(k)/s)^s &gt;= k^(s-1) and A276086(k) &lt;= A003415(k), where A003415 is the arithmetic derivative, A276086 is the primorial base exp-function, and s = bigomega(k).
 * @author Gregory Morse
 */
public class A370128 extends SmallPrimorialExpansion {

  /** Construct the sequence. */
  public A370128() {
    super(false, (n, e) -> {
      if (e.compareTo(Functions.ARD.z(n)) > 0) {
        return false;
      }
      final int s = Functions.BIG_OMEGA.i(n);
      return e.pow(s).compareTo(n.pow(s - 1).multiply(Z.valueOf(s).pow(s))) >= 0;
    });
  }
}
