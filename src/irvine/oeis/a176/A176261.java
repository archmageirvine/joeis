package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a006.A006130;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176261 Triangle T(n,k) = A006130(k) - A006130(n) + A006130(n-k) read by rows.
 * @author Gregory Morse
 */
public class A176261 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176261() {
    super(new A006130(), Z::add, (a, b) -> b.subtract(a));
  }
}
