package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A095866 Largest n-digit number - largest n-digit triangular number.
 * @author Gregory Morse
 */
public class A095866 extends LambdaSequence {

  /** Construct the sequence. */
  public A095866() {
    this(DirectSequence.forceCreate(1, new A095864()));
  }

  private A095866(final DirectSequence a095864) {
    super(1, n -> Z.valueOf(10).pow(n).subtract(1).subtract(a095864.a(Z.valueOf(n))));
  }
}
