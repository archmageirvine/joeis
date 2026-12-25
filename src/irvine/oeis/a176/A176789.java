package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A176789 a(n) = (0!! - 1!! + 2!! - 3!! + ... + (-1)^(n-1)*(n-1)!!) mod n.
 * @author Gregory Morse
 */
public class A176789 extends LambdaSequence {

  /** Construct the sequence. */
  public A176789() {
    super(1, A176789::compute);
  }

  private static Z compute(final long n) {
    return Integers.SINGLETON.sum(0, n - 1, d ->
      Z.NEG_ONE.pow(d)
      .multiply(Functions.MULTIFACTORIAL.z(2, d))).mod(Z.valueOf(n));
  }
}
