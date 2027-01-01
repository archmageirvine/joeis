package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A227224 Numbers k such that k*(sum of digits of k) is a perfect square.
 * @author Gregory Morse
 */
public class A227224 extends FilterSequence {

  /** Construct the sequence. */
  public A227224() {
    super(1, new A001477(), k -> k.multiply(Functions.DIGIT_SUM.z(k)).isSquare());
  }
}
