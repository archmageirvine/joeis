package irvine.oeis.a264;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A264922 Decimal expansion of constant z = Sum_{n&gt;=1} {2^n/n} * n/2^n, where {x} is the fractional part of x.
 * @author Gregory Morse
 */
public class A264922 extends RapidRationalSum {

  /** Construct the sequence. */
  public A264922() {
    super(0, 1, -1,
      k -> new Q(Z.ONE.shiftLeft(k).mod(k), Z.ONE.shiftLeft(k)));
  }
}
