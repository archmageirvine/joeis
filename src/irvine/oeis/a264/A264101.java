package irvine.oeis.a264;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a014.A014134;
import irvine.oeis.a020.A020757;
import irvine.oeis.a022.A022544;

/**
 * A264101 Numbers that can't be represented as the sum of two squares, two triangular numbers, or a square and a triangular number.
 * @author Gregory Morse
 */
public class A264101 extends IntersectionSequence {

  /** Construct the sequence. */
  public A264101() {
    super(new A014134(), new A020757(), new A022544());
  }
}
