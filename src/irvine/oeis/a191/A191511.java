package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191511 E.g.f. 1 - cos(3*x)^(1/3). (even powers only).
 *
 * E.g.f.: 1 - cos(3*x)^(1/3), even powers
 * @author Georg Fischer
 */
public class A191511 extends EgfSequence {

  /** Construct the sequence. */
  public A191511() {
    super(1, 2, "1-exp((log(cos((3*x)))*(1/3)))");
  }
}
