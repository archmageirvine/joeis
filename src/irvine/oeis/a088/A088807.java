package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a344.A344870;

/**
 * A088807 Number of distinct prime factors of p^p - 1 where p = prime(n).
 * @author Gregory Morse
 */
public class A088807 extends LambdaSequence {

  /** Construct the sequence. */
  public A088807() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(2, new A344870()));
  }

  private A088807(final DirectSequence a000040, final DirectSequence a344870) {
    super(1, n -> a344870.a(a000040.a(Z.valueOf(n))));
  }
}
