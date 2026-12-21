package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a289.A289626;

/**
 * A290083 Odd bisection of A289626.
 * @author Gregory Morse
 */
public class A290083 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A290083() {
    super(1, new A289626(), 1, n -> Z.TWO.multiply(n).subtract(1));
  }
}
