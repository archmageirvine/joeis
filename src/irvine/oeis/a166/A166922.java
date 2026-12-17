package irvine.oeis.a166;

import irvine.oeis.gf.EgfSequence;

/**
 * A166922 E.g.f. exp(-x)*exp(exp(2*x)/2-1/2)/2 + 1/2.
 *
 * E.g.f.: exp(-x)*exp(exp(2*x)/2-1/2)/2 + 1/2
 * @author Georg Fischer
 */
public class A166922 extends EgfSequence {

  /** Construct the sequence. */
  public A166922() {
    super(0, "((exp((-x))*exp(((exp((2*x))/2)-(1/2))))/2)+(1/2)");
  }
}
