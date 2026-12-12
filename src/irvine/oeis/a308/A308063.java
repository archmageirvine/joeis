package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A308063 Number of ordered factorizations of n into numbers with an odd number of distinct prime divisors.
 * @author Gregory Morse
 */
public class A308063 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A308063() {
    super(n -> ((Functions.OMEGA.i(n) & 1) != 0) ? Z.NEG_ONE : Z.ZERO);
  }
}
