package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324187 a(n) = A106315(A163511(n)).
 * @author Gregory Morse
 */
public class A324187 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324187() {
    super(0, new A163511(), v -> v.multiply(Functions.SIGMA0.z(v)).mod(Functions.SIGMA1.z(v)));
  }
}
