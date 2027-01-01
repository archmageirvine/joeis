package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.a328.A328171;

/**
 * A358909 Number of integer partitions of n whose parts have weakly decreasing numbers of prime factors (A001222).
 * @author Gregory Morse
 */
public class A358909 extends A328171 {

  /** Construct the sequence. */
  public A358909() {
    super(0, (a, b) -> Functions.BIG_OMEGA.i(a) >= Functions.BIG_OMEGA.i(b));
  }
}
