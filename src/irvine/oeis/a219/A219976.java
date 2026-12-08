package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A219976 Denominators of the Inverse bi-binomial transform of A164558(n)/A027642(n) read downwards antidiagonals.
 * @author Gregory Morse
 */
public class A219976 extends LambdaArray {

  /** Construct the sequence. */
  public A219976() {
    super(0, (n, k) -> Rationals.SINGLETON.sum(0, n, j -> {
      final long m = k + j;
      final Q b = m == 1 ? Q.HALF : Functions.BERNOULLI.q(m);
      return b.add(m).multiply(Binomial.binomial(n, j)).multiply(Z.valueOf(-2).pow(n - j));
    }).den());
  }
}
