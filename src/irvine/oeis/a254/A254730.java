package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.a243.A243758;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A254730 Triangle read by rows: T(n,k) = A243758(n)/(A243758(k)*A243758(n-k)).
 * @author Gregory Morse
 */
public class A254730 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A254730() {
    super(new A243758(), Z::multiply, Z::divide);
  }
}
