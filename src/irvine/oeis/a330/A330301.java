package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007047;

/**
 * A330301 Number of chains of binary reflexive matrices of order n.
 * @author Gregory Morse
 */
public class A330301 extends LambdaSequence {

  /** Construct the sequence. */
  public A330301() {
    this(DirectSequence.forceCreate(0, new A007047()));
  }

  private A330301(final DirectSequence a007047) {
    super(0, n -> a007047.a(Z.valueOf(n).square().subtract(n)));
  }
}
