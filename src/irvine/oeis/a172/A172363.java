package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003269;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172363 Triangle read by rows: T(n,k) = round(c(n)/(c(k)*c(n-k))) where c are partial products of A003269.
 * @author Gregory Morse
 */
public class A172363 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172363() {
    super(new PartialProductSequence(0, new PrependSequence(0, new A003269().skip(1), 1)), Z::multiply, ROUND);
  }
}
