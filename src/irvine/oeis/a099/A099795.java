package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a038.A038610;

/**
 * A099795 Least common multiple of 1, 2, 3, ..., prime(n)-1.
 * @author Gregory Morse
 */
public class A099795 extends LambdaSequence {

  /** Construct the sequence. */
  public A099795() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A038610()));
  }

  private A099795(final DirectSequence a000040, final DirectSequence a038610) {
    super(1, n -> a038610.a(a000040.a(Z.valueOf(n))));
  }
}
