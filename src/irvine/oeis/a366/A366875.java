package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.DirichletInverseFunction;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366875 a(n) = A349915(A163511(n)), where A349915 is the Dirichlet inverse of the arithmetic mean between the number and sum of the odd divisors of n.
 * number and sum of the odd divisors of n.
 * @author Gregory Morse
 */
public class A366875 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366875() {
    super(0, new A163511(), new DirichletInverseFunction(v -> {
      final Z odd = v.makeOdd();
      return Functions.SIGMA1.z(odd).add(Functions.SIGMA0.z(odd)).divide2();
    })::a);
  }
}
