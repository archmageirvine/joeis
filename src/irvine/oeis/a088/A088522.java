package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A088522 a(1) = 2; for n &gt; 1, a(n) = (a(n-1) + n) mod prime(n).
 * @author Gregory Morse
 */
public class A088522 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A088522() {
    super(1, 1, 0, "2");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).add(n).mod(Functions.PRIME.z(n));
  }
}
