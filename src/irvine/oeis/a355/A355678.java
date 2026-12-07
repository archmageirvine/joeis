package irvine.oeis.a355;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A355678 For any nonnegative number n with factorial base expansion Sum_{k &gt; 0} d_k * k!, a(n) = Sum_{k &gt; 0} d_k * k! * (-1)^(Sum_{i &lt; k} sign(d_i)).
 * d_k * k! * (-1)^(Sum_{i &lt; k} sign(d_i)).
 * @author Gregory Morse
 */
public class A355678 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A355678() {
    super(0, new A001477(), n -> FactorialBaseDigits.alternating(n, true));
  }
}
