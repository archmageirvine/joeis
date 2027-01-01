package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a003.A003269;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176508 Triangle, read by rows, defined by T(n, k) = b(n) - b(k) - b(n-k) + 1, b(n) = A003269(n).
 * @author Gregory Morse
 */
public class A176508 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176508() {
    super(new A003269(), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
