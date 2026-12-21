package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007088;

/**
 * A360574 Binary expansions of odd numbers with three zeros in their binary expansion.
 * @author Gregory Morse
 */
public class A360574 extends LambdaSequence {

  /** Construct the sequence. */
  public A360574() {
    this(DirectSequence.create(new A007088()), DirectSequence.forceCreate(1, new A360573()));
  }

  private A360574(final DirectSequence a007088, final DirectSequence a360573) {
    super(1, n -> a007088.a(a360573.a(Z.valueOf(n))));
  }
}
