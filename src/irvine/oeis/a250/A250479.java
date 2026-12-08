package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A250479 Even bisection of A250470: a(n) = A250470(2n).
 * @author Gregory Morse
 */
public class A250479 extends LambdaSequence {

  /** Construct the sequence. */
  public A250479() {
    this(new A250470());
  }

  private A250479(final A250470 up) {
    super(1, n -> up.a(Z.valueOf(n).multiply2()));
  }
}
