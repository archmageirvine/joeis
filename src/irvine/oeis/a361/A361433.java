package irvine.oeis.a361;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a061.A061288;

/**
 * A361433 a(n) = number of squares in the n-th antidiagonal of the natural number array, A000027.
 * @author Gregory Morse
 */
public class A361433 extends DifferenceSequence {

  /** Construct the sequence. */
  public A361433() {
    super(1, new PrependSequence(0, new A061288(), 0));
  }
}
