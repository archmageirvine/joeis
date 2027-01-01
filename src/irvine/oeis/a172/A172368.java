package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a052.A052942;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172368 Triangle read by rows: T(n,k) = round(c(n)/(c(k)*c(n-k))) where c is a sequence defined in comments.
 * @author Gregory Morse
 */
public class A172368 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172368() {
    super(new PartialProductSequence(0, new PrependSequence(0, new A052942(), 1)), Z::multiply, ROUND);
  }
}
