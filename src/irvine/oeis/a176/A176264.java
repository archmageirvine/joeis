package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a015.A015442;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176264 Triangle T(n,k) = A015442(k) - A015442(n) + A015442(n-k) read by rows.
 * @author Gregory Morse
 */
public class A176264 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176264() {
    super(new A015442().skip(1), Z::add, (a, b) -> b.subtract(a));
  }
}
