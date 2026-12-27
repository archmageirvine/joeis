package irvine.oeis.a349;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A349203 Triangle read by rows, T(n, k) = (lcm_{k=0..n} binomial(n, k)) / binomial(n, k).
 * @author Gregory Morse
 */
public class A349203 extends LambdaTriangle {

  private A349203(final DirectSequence lcm) {
    super(0, (n, k) -> lcm.a(n + 1).divide(n + 1).divide(Binomial.binomial(n, k)));
  }

  /** Construct the sequence. */
  public A349203() {
    this(DirectSequence.forceCreate(0, new A003418()));
  }
}
