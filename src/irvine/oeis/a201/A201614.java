package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A201614 Decimal expansion of Sum_{n = 1 .. infinity } (-1)^(n+1)/ prime(n)^n.
 * @author Gregory Morse
 */
public class A201614 extends RapidRationalSum {

  /** Construct the sequence. */
  public A201614() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Functions.PRIME.z(k).pow(k)));
  }
}
