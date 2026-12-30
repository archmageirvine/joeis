package irvine.oeis.a152;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A152236 A modulo two parity function as a triangle sequence: t(n,m)=Binomial[n,m]+p(n,m); Always even parity function: p(n,m)=If[Mod[Binomial[n, m], 2] == 0, Binomial[n, m], If[Mod[Binomial[ n, m], 2] == 1 &amp;&amp; Binomial[n, m] &gt; 1, 1 + Binomial[n, m], 0]].
 * @author Gregory Morse
 */
public class A152236 extends LambdaTriangle {

  /** Construct the sequence. */
  public A152236() {
    super(0, (n, k) -> {
      final Z b = Binomial.binomial(n, k);
      return b.isOne() ? b : b.multiply2().add(b.isOdd() ? 1 : 0);
    });
  }
}
