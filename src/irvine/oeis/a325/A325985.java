package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.GreedyWeightMatch;

/**
 * A325985 Inverse permutation to A325984.
 * @author Gregory Morse
 */
public class A325985 extends GreedyWeightMatch {

  /** Construct the sequence. */
  public A325985() {
    super(0, n -> Functions.DIGIT_SUM.i(3, n), Long::bitCount);
  }
}
