package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a007.A007535;

/**
 * A250199 Smallest pseudoprime (&gt;prime(n)) to base prime(n).
 * @author Gregory Morse
 */
public class A250199 extends LambdaSequence {

  /** Construct the sequence. */
  public A250199() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A007535()));
  }

  private A250199(final DirectSequence a000040, final DirectSequence a007535) {
    super(1, n -> a007535.a(a000040.a(Z.valueOf(n))));
  }
}
