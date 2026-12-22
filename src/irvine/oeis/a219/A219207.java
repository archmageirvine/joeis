package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A219207 Triangle, read by rows, where T(n,k) = binomial(n,k)^(k+1) for n&gt;=0, k=0..n.
 * @author Gregory Morse
 */
public class A219207 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A219207() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).pow(Z.valueOf(k).add(1)));
  }
}
