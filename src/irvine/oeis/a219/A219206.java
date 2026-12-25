package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A219206 Triangle, read by rows, where T(n,k) = binomial(n,k)^k for n&gt;=0, k=0..n.
 * @author Gregory Morse
 */
public class A219206 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A219206() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).pow(k));
  }
}
