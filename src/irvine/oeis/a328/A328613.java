package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328613 Starting with m = 1, p = 2 and x = n, iterate m -&gt; m * p^valuation(x,p), x -&gt; floor(x/p), p -&gt; {the next prime after p}, until x is zero. Then a(n) = product of the values of m and p that were reached at the end of the iteration.
 * @author Gregory Morse
 */
public class A328613 extends LambdaSequence {

  /** Construct the sequence. */
  public A328613() {
    super(0, n -> A328612.product(Z.valueOf(n), true));
  }
}
