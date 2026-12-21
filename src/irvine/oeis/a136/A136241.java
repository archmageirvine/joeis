package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a091.A091567;

/**
 * A136241 Numbers n among A006093 such that n^2 + n - 1 is prime.
 * @author Gregory Morse
 */
public class A136241 extends LambdaSequence {

  /** Construct the sequence. */
  public A136241() {
    this(DirectSequence.forceCreate(1, new A091567()));
  }

  private A136241(final DirectSequence a091567) {
    super(1, n -> a091567.a(Z.valueOf(n)).subtract(1));
  }
}
