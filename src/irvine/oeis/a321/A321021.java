package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A321021 a(0)=0, a(1)=1; thereafter a(n) = a(n-2)+a(n-1), keeping just the digits that appear exactly once.
 * @author Gregory Morse
 */
public class A321021 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A321021() {
    super(0, new long[] {0, 1}, (n, a) -> DigitMultiplicitySequence.select(a.apply(n - 1)
            .add(a.apply(n - 2)), false, false, Z.ZERO));
  }
}
