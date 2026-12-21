package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.a325.A325973;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A401715 a(n) = 1 if {sum of unitary divisors of n} plus {sum of squarefree divisors of n} &gt;= 2*n, otherwise 0.
 * @author Gregory Morse
 */
public class A401715 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A401715() {
    super(1, new A325973(), (n, v) -> (v.compareTo(Z.valueOf(n)) >= 0) ? Z.ONE : Z.ZERO);
  }
}
