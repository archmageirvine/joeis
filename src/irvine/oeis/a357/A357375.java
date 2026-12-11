package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A357375 Number of ordered factorizations of n into numbers &gt; 1 with an even number of distinct prime divisors.
 * @author Gregory Morse
 */
public class A357375 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A357375() {
    super(n -> ((Functions.OMEGA.i(n) & 1) == 0) ? Z.NEG_ONE : Z.ZERO);
  }
}
