package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A316431 Least common multiple divided by greatest common divisor of the integer partition with Heinz number n &gt; 1.
 * @author Gregory Morse
 */
public class A316431 extends HeinzWords {

  /** Construct the sequence. */
  public A316431() {
    super(2, p -> p.length == 0 ? new Z[0] : new Z[] {Z.valueOf(Functions.LCM.l(p) / Functions.GCD.l(p))});
  }
}
