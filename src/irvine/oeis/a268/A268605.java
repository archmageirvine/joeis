package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007504;
import irvine.oeis.a051.A051885;

/**
 * A268605 a(1) = 0; a(n+1) is the smallest integer in which the difference between its digits sum and the a(n) digits sum is equal to the n-th prime.
 * @author Gregory Morse
 */
public class A268605 extends LambdaSequence {

  /** Construct the sequence. */
  public A268605() {
    this(DirectSequence.create(new A007504()), DirectSequence.forceCreate(0, new A051885()));
  }

  private A268605(final DirectSequence a007504, final DirectSequence a051885) {
    super(1, n -> a051885.a(a007504.a(Z.valueOf(n).subtract(1))));
  }
}
