package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000720;
import irvine.oeis.a002.A002808;

/**
 * A376761 Number of primes between the n-th composite number c(n) and 2*c(n).
 * @author Gregory Morse
 */
public class A376761 extends LambdaSequence {

  /** Construct the sequence. */
  public A376761() {
    this(DirectSequence.create(new A000720()), DirectSequence.forceCreate(1, new A002808()));
  }

  private A376761(final DirectSequence a000720, final DirectSequence a002808) {
    super(1, n ->
      a000720.a(a002808.a(Z.valueOf(n)).multiply(2)).subtract(a002808.a(Z.valueOf(n))).add(n).add(1));
  }
}
