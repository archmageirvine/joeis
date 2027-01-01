package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.recur.LinearRecurrence;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172364 Triangle read by rows: T(n,k) = round(c(n)/(c(k)*c(n-k))) where c are partial products of a sequence defined in comments.
 * @author Gregory Morse
 */
public class A172364 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172364() {
    super(new PartialProductSequence(0, new PrependSequence(0, new LinearRecurrence(new long[] {1, 0, 0, 3}, new long[] {1, 1, 1, 3}), 1)), Z::multiply, ROUND);
  }
}
