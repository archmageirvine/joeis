package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001414;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A141701 Triangle read by rows: A001414 interleaved with (k-1) zeros.
 * @author Gregory Morse
 */
public class A141701 extends LambdaTriangle {

  /** Construct the sequence. */
  public A141701() {
    this(DirectSequence.forceCreate(1, new A001414()));
  }

  private A141701(final DirectSequence source) {
    super(1, 1, 1, (n, k) -> n % k == 0 ? source.a(n / k) : Z.ZERO);
  }
}
