package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A139687 Triangle T(n,k) read by rows: number of nonnegative lattice paths starting at height floor(n/2), with ceiling(n/2) up-steps and k down-steps.
 * @author Gregory Morse
 */
public class A139687 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A139687() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(new Q(n, 2).ceiling().add(k), Z.valueOf(k)).subtract(Functions.BINOMIAL.z(new Q(n, 2).ceiling().add(k), Z.valueOf(n).add(1))));
  }
}
