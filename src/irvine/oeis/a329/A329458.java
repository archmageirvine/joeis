package irvine.oeis.a329;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A329458 Decimal expansion of x such that x^x * log(x) - x^x + 1 = 0, x &gt; 1.
 * @author Gregory Morse
 */
public class A329458 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A329458() {
    super(1, CR.TWO, CR.THREE,
      x -> x.pow(x).multiply(x.log().subtract(1)).add(1));
  }
}
