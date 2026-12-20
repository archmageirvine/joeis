package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a065.A065341;

/**
 * A135386 Mersenne composites A065341 with 4 or more prime factors.
 * @author Georg Fischer
 */
public class A135386 extends FilterSequence {

  /** Construct the sequence. */
  public A135386() {
    super(1, new A065341(), v -> Functions.OMEGA.i(v) >= 4);
  }
}
