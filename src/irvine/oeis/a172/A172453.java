package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172453 Triangle T(n, k) = round( A172452(n)/(A172452(k)*A172452(n-k)) ), read by rows.
 * @author Gregory Morse
 */
public class A172453 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172453() {
    super(new A172452(), Z::multiply, ROUND);
  }
}
