package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A243985 Numbers n such that A243984(n), the sum of non-twin divisors of n, is a square.
 * @author Gregory Morse
 */
public class A243985 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A243985() {
    super(1, 1, new A243984(), Z::isSquare);
  }
}
