package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007788 Number of augmented Andr\u00e9 3-signed permutations: E.g.f. (1-sin(3*x))^(-1/3).
 * @author Sean A. Irvine
 */
public class A007788 extends EgfSequence {

  /** Construct the sequence. */
  public A007788() {
    super(0, "exp(-log(1-sin(3*x))/3)");
  }
}
