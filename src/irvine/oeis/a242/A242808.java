package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A242808 The smallest n-digit number where first k digits are divisible by k-th Fibonacci number for k = 1..n.
 * @author Georg Fischer
 */
public class A242808 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A242808() {
    super(Functions.FIBONACCI::z, Mode.MIN);
  }
}
