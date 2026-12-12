package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.a008.A008586;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A108503 Number of ordered factorizations of 4*n into even numbers.
 * @author Gregory Morse
 */
public class A108503 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A108503() {
    super(1, new DirichletInverseFunction(n -> n.isEven() ? Z.NEG_ONE : Z.ZERO), new A008586());
  }
}
