package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000196;
import irvine.oeis.a071.A071028;

/**
 * A256244 a(n) = sqrt(n + 2*A256243(n)).
 * @author Gregory Morse
 */
public class A256244 extends LambdaSequence {

  /** Construct the sequence. */
  public A256244() {
    this(DirectSequence.create(new A000196()), DirectSequence.forceCreate(0, new A071028()));
  }

  private A256244(final DirectSequence a000196, final DirectSequence a071028) {
    super(1, n -> a000196.a(Z.valueOf(n).add(1)).subtract(a071028.a(Z.valueOf(n).add(1))).add(2));
  }
}
