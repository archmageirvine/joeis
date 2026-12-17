package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191463 E.g.f. (even powers only) cos(x)^(cos(x)-1).
 *
 * E.g.f.: cos(x)^(cos(x)-1), even powers
 * @author Georg Fischer
 */
public class A191463 extends EgfSequence {

  /** Construct the sequence. */
  public A191463() {
    super(0, 2, "exp((log(cos(x))*(cos(x)-1)))");
  }
}
