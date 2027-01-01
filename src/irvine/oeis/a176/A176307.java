package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176307 Triangle T(n,k) = 1 + A176304(k) + A176304(n-k) - A176304(n), read by rows.
 * @author Gregory Morse
 */
public class A176307 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176307() {
    super(new A176304(), Z::add, (a, b) -> b.subtract(a).add(1));
  }
}
