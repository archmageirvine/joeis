package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a052.A052409;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A295931 Number of ways to write n in the form n = (x^y)^z where x, y, and z are positive integers.
 * @author Gregory Morse
 */
public class A295931 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A295931() {
    super(1, (e, n) -> n == 1 ? Z.ONE : Integers.SINGLETON.sumdiv(e, Functions.SIGMA0::z), new A052409());
  }
}
