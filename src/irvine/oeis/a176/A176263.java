package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a015.A015440;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176263 Triangle T(n,k) = A015440(k) - A015440(n) + A015440(n-k), read by rows.
 * @author Gregory Morse
 */
public class A176263 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176263() {
    super(new A015440(), Z::add, (a, b) -> b.subtract(a));
  }
}
