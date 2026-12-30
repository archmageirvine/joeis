package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A330892 Square array of polygonal numbers read by descending antidiagonals (the transpose of A317302).
 * @author Gregory Morse
 */
public class A330892 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A330892() {
    super(1, 0, 0, -1, (n, k) -> Z.valueOf(k).multiply((n - 2L) * (k - 1L) + 2).divide2());
  }
}
