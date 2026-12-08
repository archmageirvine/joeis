package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A376200 Indices where primes appear in A376198.
 * @author Gregory Morse
 */
public class A376200 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376200() {
    super(1, 1, new A376198(), Z::isPrime);
  }
}
