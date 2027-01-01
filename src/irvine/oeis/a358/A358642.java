package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A358642 Decimal expansion of the largest real solution of 2*x = 2 + log(5*x - 1).
 * @author Gregory Morse
 */
public class A358642 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A358642() {
    super(1, CR.ONE, CR.THREE,
      x -> x.multiply(2).subtract(2).exp().subtract(x.multiply(5)).add(1));
  }
}
