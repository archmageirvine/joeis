package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A257685 Left inverse for injection A255411: a(0) = 0, after which, if n = A255411(k) for some k, then a(n) = k, otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A257685 extends LambdaSequence {

  /** Construct the sequence. */
  public A257685() {
    this(DirectSequence.forceCreate(0, new A257680()), DirectSequence.forceCreate(0, new A257684()));
  }

  private A257685(final DirectSequence a257680, final DirectSequence a257684) {
    super(0, n -> Z.ONE.subtract(a257680.a(Z.valueOf(n))).multiply(a257684.a(Z.valueOf(n))));
  }
}
