package irvine.oeis.a378;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.function.Functions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A378268 Decimal expansion of Sum_{p prime} log(1+1/p)/(p*(p-1)).
 * @author Gregory Morse
 */
public class A378268 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A378268() {
    super(0, SeriesEulerProduct.sum(k -> Functions.HARMONIC.q(k - 2).subtract(Functions.HARMONIC.q((k - 2) / 2))));
  }
}
