package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a126.A126772;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172353 Triangle t(n,k) of Padovan factorial ratios c(n)/(c(k)*c(n-k)) where c(n) = A126772(n).
 * @author Gregory Morse
 */
public class A172353 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172353() {
    super(new PrependSequence(0, new A126772(), 1), Z::multiply, Z::divide);
  }
}
