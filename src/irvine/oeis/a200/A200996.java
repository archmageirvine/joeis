package irvine.oeis.a200;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a034.A034693;
import irvine.oeis.a053.A053989;

/**
 * A200996 Least upper limit for numbers u and v such that u*n-1 and v*n+1 are both prime, u and v not necessarily distinct.
 * @author Gregory Morse
 */
public class A200996 extends LambdaSequence {

  /** Construct the sequence. */
  public A200996() {
    this(DirectSequence.forceCreate(1, new A034693()), DirectSequence.forceCreate(1, new A053989()));
  }

  private A200996(final DirectSequence a034693, final DirectSequence a053989) {
    super(1, n -> a053989.a(Z.valueOf(n)).max(a034693.a(Z.valueOf(n))));
  }
}
