package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000035;
import irvine.oeis.a002.A002265;
import irvine.oeis.a030.A030101;

/**
 * A173922 In the sequence of nonnegative integers substitute all n by 2^floor(n/4) occurrences of (n mod 2).
 * @author Gregory Morse
 */
public class A173922 extends LambdaSequence {

  /** Construct the sequence. */
  public A173922() {
    this(DirectSequence.create(new A000035()), DirectSequence.forceCreate(0, new A002265()), DirectSequence.create(new A030101()));
  }

  private A173922(final DirectSequence a000035, final DirectSequence a002265, final DirectSequence a030101) {
    super(0, n -> a000035.a(a002265.a(a030101.a(Z.valueOf(n).add(4)))));
  }
}
