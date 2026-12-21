package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000695;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A163233 Two-dimensional Binary Reflected Gray Code: a(i,j) = bits of binary expansion of A003188(i) interleaved with that of A003188(j).
 * @author Gregory Morse
 */
public class A163233 extends LambdaTriangle {

  private static final A000695 SPREAD = new A000695();

  protected A163233(final boolean transpose, final boolean swap) {
    super(0, (n, k) -> {
      final Z x = SPREAD.a(Functions.GRAY_ENCODE.z(transpose ? k : n - k));
      final Z y = SPREAD.a(Functions.GRAY_ENCODE.z(transpose ? n - k : k));
      // Interchanging 2 and 3 in base 4 toggles the low bit wherever the high bit is set.
      return y.multiply2().add(swap ? x.xor(y) : x);
    });
  }

  /** Construct the sequence. */
  public A163233() {
    this(false, false);
  }
}
