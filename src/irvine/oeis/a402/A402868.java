package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A402868 Decimal expansion of the least x &gt; 0 satisfying 6*sec(x) = x.
 * @author Gregory Morse
 */
public class A402868 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A402868() {
    super(1, CR.SIX, CR.valueOf(6.25),
      x -> x.multiply(x.cos()).subtract(6));
  }
}
