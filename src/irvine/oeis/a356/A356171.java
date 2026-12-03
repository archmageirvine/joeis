package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A356171 Odd numbers that are not divisible by two consecutive prime numbers.
 * @author Gregory Morse
 */
public class A356171 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A356171() {
    super(1, 1, new A356172(), Z.ONE::equals);
  }
}
