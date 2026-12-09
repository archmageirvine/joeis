package irvine.oeis.a329;

import irvine.math.z.Binomial;
import irvine.oeis.a135.A135922;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A329154 Coefficients of polynomials related to the sum of Gaussian binomial coefficients for q = 2. Triangle read by rows, T(n,k) for 0 &lt;= k &lt;= n.
 * by rows, T(n,k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A329154 extends LambdaTriangle {

  /** Construct the sequence. */
  public A329154() {
    this(MemorySequence.cachedSequence(new A135922()));
  }

  private A329154(final MemorySequence model) {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(model.a(n - k)));
  }
}
