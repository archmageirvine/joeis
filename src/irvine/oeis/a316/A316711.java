package irvine.oeis.a316;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A316711 Decimal expansion of s:= t/(t - 1), with the tribonacci constant t = A058265.
 * @author Gregory Morse
 */
public class A316711 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A316711() {
    super(1, CR.ONE
      .add(CR.valueOf(19)
        .add(CR.valueOf(33).sqrt().multiply(3)).pow(CR.ONE_THIRD))
      .add(CR.valueOf(19)
        .subtract(CR.valueOf(33).sqrt().multiply(3)).pow(CR.ONE_THIRD)).divide(CR.valueOf(-2)
        .add(CR.valueOf(19)
          .add(CR.valueOf(33).sqrt().multiply(3)).pow(CR.ONE_THIRD))
        .add(CR.valueOf(19)
          .subtract(CR.valueOf(33).sqrt().multiply(3)).pow(CR.ONE_THIRD))));
  }
}
