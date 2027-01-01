package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176339 Triangle T(n,k) = 1 - A176337(k) - A176337(n-k) + A176337(n) read by rows.
 * @author Gregory Morse
 */
public class A176339 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176339() {
    super(new A176337(), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
