package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A362534 Numerators of the ratio of the symmetry-constrained bound to the adiabatic bound on polarization transfer in AXn spin-1/2 systems.
 * @author Gregory Morse
 */
public class A362534 extends LambdaSequence {

  /** Construct the sequence. */
  public A362534() {
    super(1, n ->
      new Q(new Q(n, 2).ceiling()).divide(new Q(Z.ONE.shiftLeft(n))
        .multiply(new Q(Functions.BINOMIAL.z(Z.valueOf(n), new Q(n, 2).ceiling())).pow(-1))
        .subtract(1)).num());
  }
}
