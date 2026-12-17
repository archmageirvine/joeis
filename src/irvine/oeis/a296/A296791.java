package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296791 Expansion of e.g.f. sech(x*sec(x)) (even powers only).
 *
 * E.g.f.: sech(x*sec(x)), even powers
 * @author Georg Fischer
 */
public class A296791 extends EgfSequence {

  /** Construct the sequence. */
  public A296791() {
    super(0, 2, "sech((x*sec(x)))");
  }
}
