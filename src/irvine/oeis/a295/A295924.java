package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a052.A052409;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A295924 Number of twice-factorizations of n of type (R,P,R).
 * @author Gregory Morse
 */
public class A295924 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A295924() {
    super(1, (e, n) -> n == 1 ? Z.ONE : Integers.SINGLETON.sumdiv(e, Functions.PARTITIONS::z), new A052409());
  }
}
