package irvine.oeis.a209;

import irvine.oeis.gf.EgfSequence;

/**
 * A209801 The number of partitions of the set [n] where each element can be colored 1 or 2 avoiding the patterns 1^11^2 in the equality sense.
 *
 * E.g.f.: exp( (1+x)*exp(x) - 1 )
 * @author Georg Fischer
 */
public class A209801 extends EgfSequence {

  /** Construct the sequence. */
  public A209801() {
    super(0, "exp((((1+x)*exp(x))-1))");
  }
}
