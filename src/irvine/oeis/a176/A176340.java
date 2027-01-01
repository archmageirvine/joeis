package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176340 Triangle T(n,k) = 1 - A176338(k) - A176338(n-k) + A176338(n) read by rows.
 * @author Gregory Morse
 */
public class A176340 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176340() {
    super(new A176338(), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
