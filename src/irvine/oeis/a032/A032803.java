package irvine.oeis.a032;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A032803 Expansion of Sum_{i&gt;=0} q^i*theta_3^i.
 * @author Sean A. Irvine
 */
public class A032803 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A032803() {
    super(0, "1/(1-x*A000122(x))");
  }
}
