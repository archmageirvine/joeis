package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A381437 Last part of the section-sum partition of the prime indices of n.
 * @author Gregory Morse
 */
public class A381437 extends HeinzWords {

  /** Construct the sequence. */
  public A381437() {
    super(p -> {
      final Z[] sums = A381436.sections(p);
      return sums.length == 0 ? Z.ZERO : sums[sums.length - 1];
    });
  }
}
