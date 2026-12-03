package irvine.oeis.a352;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A352111 In the factorial base expansion of n, replace each place value, say k! with k &gt; 0, by (-1)^(k-1) * k!.
 * @author Gregory Morse
 */
public class A352111 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A352111() {
    super(0, new A001477(), n -> FactorialBaseDigits.alternating(n, false));
  }
}
