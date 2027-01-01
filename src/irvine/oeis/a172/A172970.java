package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172970 Triangle T(n, k) = A172452(n) - A172452(k) - A172452(n-k), read by rows.
 * @author Gregory Morse
 */
public class A172970 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172970() {
    super(new A172452(), Z::add, Z::subtract);
  }
}
