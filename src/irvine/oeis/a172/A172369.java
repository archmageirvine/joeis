package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.recur.LinearRecurrence;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172369 Triangle read by rows: T(n,k,q) = round(c(n)/(c(k)*c(n-k))) where c are partial products of a sequence defined in comments.
 * @author Gregory Morse
 */
public class A172369 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172369() {
    super(new PartialProductSequence(0, new PrependSequence(0, new LinearRecurrence(new long[] {3, 0, 0, 1}, new long[] {1, 1, 1, 1}), 1)), Z::multiply, ROUND);
  }
}
