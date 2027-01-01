package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A350496 Positive integers k such that if p is the largest prime less than k then k - p is prime.
 * @author Gregory Morse
 */
public class A350496 extends FilterSequence {

  /** Construct the sequence. */
  public A350496() {
    super(1, new A000027(), k -> k.compareTo(Z.TWO) > 0 && k.subtract(Functions.PREV_PRIME.z(k)).isProbablePrime());
  }
}
