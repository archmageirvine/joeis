package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.a051.A051179;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A173475 Triangle T(n, k) = c(n)/(c(k)*c(n-k)) where c(n) = Product_{j=0..n} A051179(j), read by rows.
 * @author Gregory Morse
 */
public class A173475 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A173475() {
    super(new PartialProductSequence(0, new A051179()), Z::multiply, Z::divide);
  }
}
