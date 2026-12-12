package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A351429 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. 1/(1 + f^k(x)), where f(x) = exp(x) - 1.
 * @author Gregory Morse
 */
public class A351429 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A351429() {
    super(0, 0, 0, new LambdaSequence(1, n -> Z.ONE),
      n -> Functions.FACTORIAL.z(n).multiply(Z.NEG_ONE.pow(n)));
  }
}
