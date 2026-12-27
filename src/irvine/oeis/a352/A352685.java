package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a011.A011971;
import irvine.oeis.a046.A046934;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A352685 Array of Aitken-Bell triangles of order m (read by rows) read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A352685 extends LambdaTriangle {

  private A352685(final DirectSequence zero, final DirectSequence one) {
    // The Aitken recurrence is linear in the initial value.
    super(0, (n, k) -> {
      final Z t = zero.a(k);
      return t.add(one.a(k).subtract(t).multiply(n - k));
    });
  }

  /** Construct the sequence. */
  public A352685() {
    this(DirectSequence.create(new A046934()), DirectSequence.create(new A011971()));
  }
}
