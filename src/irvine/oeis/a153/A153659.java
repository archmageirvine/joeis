package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a074.A074206;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A153659 Triangle read by rows. A074206 interleaved with k-1 zeros in the k-th column.
 * @author Gregory Morse
 */
public class A153659 extends LambdaTriangle {

  /** Construct the sequence. */
  public A153659() {
    this(DirectSequence.forceCreate(0, new A074206()));
  }

  private A153659(final DirectSequence source) {
    super(1, 1, 1, (n, k) -> n % k == 0 ? source.a(n / k) : Z.ZERO);
  }
}
