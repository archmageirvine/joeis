package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a008.A008683;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A130070 Moebius transform of A130069.
 * @author Gregory Morse
 */
public class A130070 extends LambdaTriangle {

  /** Construct the sequence. */
  public A130070() {
    this(new DirichletConvolutionSequence(new A008683(), 1, new A000040(), 1));
  }

  private A130070(final DirectSequence transform) {
    // When k divides n, the matrix product sums mu(n/(k*d))*prime(d) over d dividing n/k.
    super(1, 1, 1, (n, k) -> n % k == 0 ? transform.a(n / k) : Z.ZERO);
  }
}
