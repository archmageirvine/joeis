package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A096614 Decimal expansion of Sum_{n&gt;=1} f(2^n)/2^n, where f(n) is the number of even digits in n.
 * @author Gregory Morse
 */
public class A096614 extends RapidRationalSum {

  /** Construct the sequence. */
  public A096614() {
    super(1, 1, -1,
      k -> new Q(Z.ONE.shiftLeft(k).toString().chars().filter(c -> (c & 1) == 0).count(), Z.ONE.shiftLeft(k)));
  }
}
