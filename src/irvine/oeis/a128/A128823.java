package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a072.A072354;

/**
 * A128823 a(n) is the sum of all n-digit Fibonacci numbers.
 * @author Gregory Morse
 */
public class A128823 extends LambdaSequence {

  /** Construct the sequence. */
  public A128823() {
    this(DirectSequence.forceCreate(0, new A000045()), DirectSequence.forceCreate(1, new A072354()));
  }

  private A128823(final DirectSequence a000045, final DirectSequence a072354) {
    super(1, n ->
      a000045.a(a072354.a(Z.valueOf(n).add(1)).add(1)).subtract(a000045.a(a072354.a(Z.valueOf(n))
        .add(1))));
  }
}
