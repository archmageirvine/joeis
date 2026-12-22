package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A167284 A triangular sequence related to the EulerPhi function: t(n,k)=If[Mod[k, n] == 0 &amp;&amp; (Mod[k, EulerPhi[n]] == 0), 1, Mod[k, n] ^ Mod[k, EulerPhi[n]]].
 * @author Gregory Morse
 */
public class A167284 extends LambdaTable {

  /** Construct the sequence. */
  public A167284() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = (Z.valueOf(k).mod(Z.valueOf(n)).equals(Z.valueOf(0)) && Z.valueOf(k)
        .mod(Functions.PHI.z(Z.valueOf(n))).equals(Z.valueOf(0))) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(k).mod(Z.valueOf(n))).pow(Z.valueOf(k).mod(Functions.PHI.z(Z.valueOf(n))).longValueExact());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
