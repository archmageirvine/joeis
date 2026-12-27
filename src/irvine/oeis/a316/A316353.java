package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.a161.A161407;

/**
 * A316353 Number of partitions of positive integer n such that all parts are less than the square root of n.
 * @author Gregory Morse
 */
public class A316353 extends A161407 {

  /** Construct the sequence. */
  public A316353() {
    super(1, n -> n, n -> Functions.SQRT.i(n - 1));
  }
}
