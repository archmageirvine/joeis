package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005836;
import irvine.oeis.a062.A062050;

/**
 * A107681 Repeat(first 2^k numbers with no 2 in ternary representation) for k&gt;0.
 * @author Gregory Morse
 */
public class A107681 extends LambdaSequence {

  /** Construct the sequence. */
  public A107681() {
    this(DirectSequence.forceCreate(1, new A005836()), DirectSequence.forceCreate(1, new A062050()));
  }

  private A107681(final DirectSequence a005836, final DirectSequence a062050) {
    super(1, n -> a005836.a(a062050.a(Z.valueOf(n).add(1))));
  }
}
