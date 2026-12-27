package irvine.oeis.a403;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a045.A045954;
import irvine.oeis.a402.A402424;

/**
 * A403265 Smallest k such that the k-th and all later rows of the triangle of iterated absolute differences of the first n differences between even lucky numbers contain no entries exceeding 2 (the row of the gaps itself is row 0).
 * @author Sean A. Irvine
 */
public class A403265 extends A402424 {

  /** Construct the sequence. */
  public A403265() {
    super(new DifferenceSequence(new A045954()));
  }
}
