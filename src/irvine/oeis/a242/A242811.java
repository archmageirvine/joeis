package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A242811 a(n) is the largest n-digit number whose truncation after its first k digits is divisible by the k-th Lucas number (A000032(n)) for k = 1..n.
 * @author Georg Fischer
 */
public class A242811 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A242811() {
    super(Functions.LUCAS::z, Mode.MAX);
  }
}
