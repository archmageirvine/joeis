package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A158565 A modulo two based Pascal's triangle using powers of two for even and powers of three for odd: t(n,m)=If[Mod[Binomial[n, m], 2] == 0 &amp;&amp; m &lt;= Floor[n/2], 2^m, If[Mod[Binomial[n, m], 2] == 0 &amp;&amp; m &gt; Floor[n/2], 2^(n - m), If[Mod[Binomial[n, m], 2] == 1 &amp;&amp; m &lt;= Floor[n/2], 3^m, If[Mod[Binomial[n, m], 2] == 1 &amp;&amp; m &gt; Floor[n/2], 3^(n - m), 0]]]].
 * @author Gregory Morse
 */
public class A158565 extends LambdaTriangle {

  /** Construct the sequence. */
  public A158565() {
    super(0, (n, k) -> ((n & k) == k ? Z.THREE : Z.TWO).pow(Math.min(k, n - k)));
  }
}
