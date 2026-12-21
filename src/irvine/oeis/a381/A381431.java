package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A381431 Heinz number of the section-sum partition of the prime indices of n.
 * @author Gregory Morse
 */
public class A381431 extends HeinzWords {

  /** Construct the sequence. */
  public A381431() {
    super(p -> {
      Z res = Z.ONE;
      for (final Z s : A381436.sections(p)) {
        res = res.multiply(Functions.PRIME.z(s));
      }
      return res;
    });
  }
}
