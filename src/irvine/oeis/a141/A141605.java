package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.a006.A006722;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A141605 Triangle read by rows: T(n, k) = A006722(n)/(A006722(k)*A006722(n-k)).
 * @author Gregory Morse
 */
public class A141605 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A141605() {
    super(new A006722(), Z::multiply, ROUND);
  }
}
