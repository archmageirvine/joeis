package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A351420 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where column k is the expansion of e.g.f. -log(1 - f^(k-1)(x)), where f(x) = log(1+x).
 * @author Gregory Morse
 */
public class A351420 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A351420() {
    super(1, 1, 1, new LambdaSequence(1, n -> Functions.FACTORIAL.z(n - 1).multiply(Z.NEG_ONE.pow(n - 1))),
      n -> n == 0 ? Z.ZERO : Functions.FACTORIAL.z(n - 1));
  }
}
