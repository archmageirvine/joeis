package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.recur.LinearRecurrence;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172355 Triangle t(n,k) read by rows: generalized Padovan factorial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Padovan sequence with multiplier m=5.
 * @author Gregory Morse
 */
public class A172355 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172355() {
    super(new PartialProductSequence(0, new PrependSequence(0, new LinearRecurrence(new long[] {1, 5, 0}, new long[] {1, 1, 5}), 1)), Z::multiply, Z::divide);
  }
}
