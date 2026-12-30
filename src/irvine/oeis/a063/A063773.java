package irvine.oeis.a063;

import irvine.math.z.Z;
import irvine.oeis.FigurateDivisorSieve;

/**
 * A063773 Smallest number that is centered polygonal in exactly n ways.
 * @author Gregory Morse
 */
public class A063773 extends FigurateDivisorSieve {

  /** Construct the sequence. */
  public A063773() {
    super(k -> k * (k + 1L) / 2, 3, false);
  }

  @Override
  public Z next() {
    // m+1 is centered k-gonal iff m = k*T(i), k >= 3.
    return super.next().add(1);
  }
}
