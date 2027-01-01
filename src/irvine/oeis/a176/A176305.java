package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a002.A002627;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176305 Triangle T(n,k) = 1 -A002627(k) -A002627(n-k) +A002627(n), read by rows.
 * @author Gregory Morse
 */
public class A176305 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176305() {
    super(new A002627(), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
