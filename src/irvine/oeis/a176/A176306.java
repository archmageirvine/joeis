package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176306 Triangle T(n,k) = 1 - A176304(k) - A176304(n-k) + A176304(n), read by rows.
 * @author Gregory Morse
 */
public class A176306 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176306() {
    super(new A176304(), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
