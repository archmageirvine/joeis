package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001359;

/**
 * A104214 Numbers n such that the sum of the digits of the n-th lower twin prime is prime.
 * @author Gregory Morse
 */
public class A104214 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A104214() {
    super(1, 1, new A001359(), n -> Functions.DIGIT_SUM.z(n).isProbablePrime());
  }
}
