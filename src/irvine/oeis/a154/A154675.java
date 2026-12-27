package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A154675 Averages of twin prime pairs k such that k*13 and k/13 are squares.
 * @author Gregory Morse
 */
public class A154675 extends LambdaSequence {

  /** Construct the sequence. */
  public A154675() {
    this(DirectSequence.forceCreate(1, new A154775()));
  }

  private A154675(final DirectSequence a154775) {
    super(1, n -> a154775.a(Z.valueOf(n)).square().multiply(468));
  }
}
