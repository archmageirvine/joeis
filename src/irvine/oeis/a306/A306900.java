package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A306900 a(n) is the total number of sum of weighted records over set partitions of [n].
 * @author Gregory Morse
 */
public class A306900 extends LambdaSequence {

  /** Construct the sequence. */
  public A306900() {
    super(0, n -> Functions.BELL.z(n + 3).subtract(Functions.BELL.z(n + 2)).multiply(3)
      .subtract(Functions.BELL.z(n + 1).multiply(4 * n + 7))
      .subtract(Functions.BELL.z(n).multiply(2 * n + 2)).divide(4));
  }
}
