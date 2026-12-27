package irvine.oeis.a142;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a061.A061397;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A142971 Triangle read by rows: A061397 with negative signs interleaved with (k-1) zeros.
 * @author Gregory Morse
 */
public class A142971 extends LambdaTriangle {

  /** Construct the sequence. */
  public A142971() {
    this(DirectSequence.forceCreate(1, new A061397()));
  }

  private A142971(final DirectSequence source) {
    super(1, 1, 1, (n, k) -> n % k == 0 ? source.a(n / k).negate() : Z.ZERO);
  }
}
