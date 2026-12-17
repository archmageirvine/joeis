package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013242 Expansion of e.g.f. arctanh(log(x+1) - tan(x)).
 * @author Sean A. Irvine
 */
public class A013242 extends EgfSequence {

  /** Construct the sequence. */
  public A013242() {
    super(0, "atanh((log(1+x)-tan(x)))");
  }
}
