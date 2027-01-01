package irvine.oeis.a342;

import irvine.oeis.a328.A328171;

/**
 * A342094 Number of integer partitions of n with no adjacent parts having quotient &gt; 2.
 * @author Gregory Morse
 */
public class A342094 extends A328171 {

  /** Construct the sequence. */
  public A342094() {
    super(0, (a, b) -> a <= 2 * b);
  }
}
