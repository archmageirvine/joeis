package irvine.oeis.a215;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A215668 Decimal expansion of the zero z in (0,Pi/2) of the function sin(sin(x))/sin(x) - cos(cos(x))/cos(x).
 * @author Gregory Morse
 */
public class A215668 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A215668() {
    super(0, CR.valueOf(0.5), CR.ONE,
      x -> x.sin().sin().divide(x.sin()).subtract(x.cos().cos().divide(x.cos())));
  }
}
