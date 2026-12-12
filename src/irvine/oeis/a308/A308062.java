package irvine.oeis.a308;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A308062 Number of ordered factorizations of n into Fibonacci numbers &gt; 1.
 * @author Gregory Morse
 */
public class A308062 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A308062() {
    super(n -> Predicates.FIBONACCI.is(n) ? Z.NEG_ONE : Z.ZERO);
  }
}
