package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A363007 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. 1/(1 - f^k(x)), where f(x) = exp(x) - 1.
 * @author Gregory Morse
 */
public class A363007 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A363007() {
    super(0, 0, 0, new LambdaSequence(1, n -> Z.ONE), n -> Functions.FACTORIAL.z(n));
  }
}
