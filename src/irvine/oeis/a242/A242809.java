package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A242809 a(n) is the largest n-digit number whose truncation after its first k digits is divisible by the k-th Fibonacci number for k = 1..n.
 * @author Georg Fischer
 */
public class A242809 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A242809() {
    super(Functions.FIBONACCI::z, Mode.MAX);
  }
}
