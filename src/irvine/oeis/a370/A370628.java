package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a280.A280864;

/**
 * A370628 a(n) = GCD(A280864(n), A280864(n+1)).
 * @author Gregory Morse
 */
public class A370628 extends LambdaSequence {

  /** Construct the sequence. */
  public A370628() {
    this(DirectSequence.forceCreate(1, new A280864()));
  }

  private A370628(final DirectSequence a280864) {
    super(1, n -> Functions.GCD.z(a280864.a(Z.valueOf(n)), a280864.a(Z.valueOf(n).add(1))));
  }
}
