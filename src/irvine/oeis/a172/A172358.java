package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a159.A159284;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172358 Triangle read by rows: T(n,k) = round(c(n)/(c(k)*c(n-k))) where c are partial products of a sequence defined in comments.
 * @author Gregory Morse
 */
public class A172358 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172358() {
    super(new PartialProductSequence(0, new PrependSequence(0, new A159284().skip(1), 1)), Z::multiply, ROUND);
  }
}
