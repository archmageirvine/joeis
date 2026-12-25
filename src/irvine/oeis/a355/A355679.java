package irvine.oeis.a355;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a352.A352112;

/**
 * A355679 For any nonnegative number n with primorial base expansion Sum_{k &gt;= 0} d_k * A002110(k), a(n) = Sum_{k &gt;= 0} d_k * A002110(k) * (-1)^(Sum_{i &lt; k} sign(d_i)).
 * @author Gregory Morse
 */
public class A355679 extends LambdaSequence {

  /** Construct the sequence. */
  public A355679() {
    super(0, n -> A352112.signed(n, true));
  }
}
