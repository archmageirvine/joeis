package irvine.oeis.a183;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A183054 h(-24*n+1) where h(d) is the class number of the quadratic field with discriminant d.
 * @author Gregory Morse
 */
public class A183054 extends LambdaSequence {

  /** Construct the sequence. */
  public A183054() {
    super(1, n -> Z.valueOf(LongUtils.classNumber(-Functions.CORE.l(24L * n - 1))));
  }
}
