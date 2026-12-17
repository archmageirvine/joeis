package irvine.oeis.a103;

import irvine.oeis.gf.EgfSequence;

/**
 * A103437 Sum_{i&gt;=1} (i^n*Lucas(i)/2^i).
 *
 * E.g.f.: 2*exp(x)*(exp(x)+1)/(4-2*exp(x)-exp(2*x))
 * @author Georg Fischer
 */
public class A103437 extends EgfSequence {

  /** Construct the sequence. */
  public A103437() {
    super(0, "((2*exp(x))*(exp(x)+1))/((4-(2*exp(x)))-exp((2*x)))");
  }
}
