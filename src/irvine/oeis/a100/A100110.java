package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A100110 Write n in decimal and replace each digit d with prime(d+1), add overflow to the next position left.
 * @author Gregory Morse
 */
public class A100110 extends LambdaSequence {

  /** Construct the sequence. */
  public A100110() {
    super(0, n -> n == 0 ? Z.TWO : ZUtils.iterate(n, Z.ZERO, (v, d, k) -> v.add(Functions.PRIME.z(d + 1).multiply(Z.TEN.pow(k)))));
  }
}
