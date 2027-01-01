package irvine.oeis.a192;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a187.A187824;

/**
 * A192129 a(n) is difference of indices of terms &gt;= 9 in A187824.
 * @author Gregory Morse
 */
public class A192129 extends DifferenceSequence {

  /** Construct the sequence. */
  public A192129() {
    super(1, new FilterPositionSequence(1, 2, new A187824(), n -> n.compareTo(9) >= 0));
  }
}
