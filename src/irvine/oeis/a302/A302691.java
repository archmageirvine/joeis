package irvine.oeis.a302;

import irvine.oeis.gf.EgfSequence;

/**
 * A302691 Number of broken alternating permutations of n things.
 *
 * E.g.f.: (cos(x)-sin(x)+x-1)/(sin(x)-1)
 * @author Georg Fischer
 */
public class A302691 extends EgfSequence {

  /** Construct the sequence. */
  public A302691() {
    super(0, "(((cos(x)-sin(x))+x)-1)/(sin(x)-1)");
  }
}
