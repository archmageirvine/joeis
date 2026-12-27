package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a068.A068505;

/**
 * A089583 Numbers n which are a multiple of A068505(n) (= n read in base m+1 where m = largest digit of n).
 * @author Gregory Morse
 */
public class A089583 extends FilterPositionSequence {

  protected A089583(final boolean proper) {
    super(1, 1, new A068505(), (n, v) -> (!proper || v.compareTo(Z.valueOf(n)) < 0) && Z.valueOf(n).mod(v).isZero());
  }

  /** Construct the sequence. */
  public A089583() {
    this(false);
  }
}
