package irvine.oeis.a326;

import irvine.oeis.PrependSequence;
import irvine.oeis.transform.Stirling1TransformSequence;

/**
 * A326432 E.g.f.: exp(-3) * Sum_{n&gt;=0} ((1+x)^n + 2)^n / n!.
 * @author Gregory Morse
 */
public class A326432 extends PrependSequence {

  /** Construct the sequence. */
  public A326432() {
    super(0, new Stirling1TransformSequence(0, new A326434()).skip(), 1);
  }
}
