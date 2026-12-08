package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.DirichletInverseFunction;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368694 Dirichlet inverse of the highest power of two that divides sigma(n), applied to A163511(n).
 * @author Gregory Morse
 */
public class A368694 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A368694() {
    super(0, new A163511(), new DirichletInverseFunction(v -> Z.ONE.shiftLeft(Functions.SIGMA1.z(v).getLowestSetBit()))::a);
  }
}
