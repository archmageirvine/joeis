package irvine.oeis.a152;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A152237 A modulo two parity function as a triangle sequence:k=1; t(n,m)=Binomial[n,m]+p(n,m); Always even parity function: p(n,m)=If[Mod[Binomial[n, m], 2] == 0, 2^(k - 1)*Binomial[n, m], If[Mod[Binomial[n, m], 2] == 1 &amp;&amp; Binomial[n, m] &gt; 1, 2^k* Binomial[n, m], 0]].
 * @author Gregory Morse
 */
public class A152237 extends LambdaTriangle {

  protected A152237(final int exponent) {
    super(0, (n, k) -> {
      final Z b = Binomial.binomial(n, k);
      return b.isOne() ? b : b.add(b.shiftLeft(b.isOdd() ? exponent : exponent - 1));
    });
  }

  /** Construct the sequence. */
  public A152237() {
    this(1);
  }
}
