package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a120.A120007;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A141700 Triangle read by rows: A120007 interleaved with (k-1) zeros.
 * @author Gregory Morse
 */
public class A141700 extends LambdaTriangle {

  /** Construct the sequence. */
  public A141700() {
    this(DirectSequence.forceCreate(1, new A120007()));
  }

  private A141700(final DirectSequence source) {
    super(1, 1, 1, (n, k) -> n % k == 0 ? source.a(n / k) : Z.ZERO);
  }
}
