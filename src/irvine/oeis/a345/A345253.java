package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a059.A059893;
import irvine.oeis.a232.A232560;

/**
 * A345253 Maximal Fibonacci tree: Arrangement of the positive integers as labels of a complete binary tree.
 * @author Gregory Morse
 */
public class A345253 extends LambdaSequence {

  /** Construct the sequence. */
  public A345253() {
    this(DirectSequence.create(new A059893()), DirectSequence.forceCreate(1, new A232560()));
  }

  private A345253(final DirectSequence a059893, final DirectSequence a232560) {
    super(1, n -> a232560.a(a059893.a(Z.valueOf(n))));
  }
}
