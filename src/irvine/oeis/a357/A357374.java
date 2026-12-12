package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A357374 Number of ordered factorizations of n into numbers &gt; 1 with an even number of prime divisors (prime factors counted with multiplicity).
 * @author Gregory Morse
 */
public class A357374 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A357374() {
    super(n -> ((Functions.BIG_OMEGA.i(n) & 1) == 0) ? Z.NEG_ONE : Z.ZERO);
  }
}
