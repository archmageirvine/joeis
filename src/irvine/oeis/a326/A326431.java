package irvine.oeis.a326;

import irvine.oeis.PrependSequence;
import irvine.oeis.transform.Stirling1TransformSequence;

/**
 * A326431 E.g.f.: exp(-2) * Sum_{n&gt;=0} ((1+x)^n + 1)^n / n!.
 * @author Gregory Morse
 */
public class A326431 extends PrependSequence {

  /** Construct the sequence. */
  public A326431() {
    super(0, new Stirling1TransformSequence(0, new A326433()).skip(), 1);
  }
}
