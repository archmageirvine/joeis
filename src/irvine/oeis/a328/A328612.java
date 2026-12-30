package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328612 Starting with m = 1, p = 2 and x = n, iterate m -&gt; m * p^valuation(x,p), x -&gt; floor(x/p), p -&gt; {next prime after p}, until x is zero. Then a(n) = {the value of m at the end of iteration}.
 * @author Gregory Morse
 */
public class A328612 extends LambdaSequence {

  /** Construct the sequence. */
  public A328612() {
    super(0, n -> product(Z.valueOf(n), false));
  }

  static Z product(Z n, final boolean includeNextPrime) {
    Z m = Z.ONE;
    Z p = Z.TWO;
    while (!n.isZero()) {
      m = m.multiply(p.pow(Functions.VALUATION.i(n, p)));
      n = n.divide(p);
      p = Functions.NEXT_PRIME.z(p);
    }
    return includeNextPrime ? m.multiply(p) : m;
  }
}
