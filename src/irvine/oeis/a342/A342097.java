package irvine.oeis.a342;

import irvine.oeis.a328.A328171;

/**
 * A342097 Number of strict integer partitions of n with no adjacent parts having quotient &gt;= 2.
 * @author Gregory Morse
 */
public class A342097 extends A328171 {

  /** Construct the sequence. */
  public A342097() {
    super(1, (a, b) -> a > b && a < 2 * b);
  }
}
