package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SmallPrimorialExpansion;

/**
 * A370127 Numbers k such that (A276086(k)/s)^s &lt; k^(s-1), where A276086 is the primorial base exp-function, and s = bigomega(k).
 * @author Gregory Morse
 */
public class A370127 extends SmallPrimorialExpansion {

  /** Construct the sequence. */
  public A370127() {
    super(false, (n, e) -> {
      final int s = Functions.BIG_OMEGA.i(n);
      return e.pow(s).compareTo(n.pow(s - 1).multiply(Z.valueOf(s).pow(s))) < 0;
    });
  }
}
