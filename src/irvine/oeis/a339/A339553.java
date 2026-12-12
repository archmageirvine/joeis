package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A339553 Number of ordered factorizations of n into perfect powers &gt; 1.
 * @author Gregory Morse
 */
public class A339553 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A339553() {
    super(n -> Predicates.POWER.is(n) ? Z.NEG_ONE : Z.ZERO);
  }
}
