package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A280701 a(n) = n - A280704(n).
 * @author Gregory Morse
 */
public class A280701 extends LambdaSequence {

  /** Construct the sequence. */
  public A280701() {
    this(DirectSequence.forceCreate(1, new A280704()));
  }

  private A280701(final DirectSequence a280704) {
    super(1, n -> Z.valueOf(n).subtract(a280704.a(Z.valueOf(n))));
  }
}
