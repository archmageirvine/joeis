package irvine.oeis.a316;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A316710 Decimal expansion of the absolute value of the imaginary part of the complex conjugated solutions of the tribonacci equation t^3 - t^2 - t - 1 = 0.
 * @author Gregory Morse
 */
public class A316710 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A316710() {
    super(0, CR.THREE.sqrt().divide(6).multiply(CR.valueOf(19)
        .add(CR.valueOf(33).sqrt().multiply(3)).pow(CR.ONE_THIRD)
        .subtract(CR.valueOf(19)
          .subtract(CR.valueOf(33).sqrt().multiply(3)).pow(CR.ONE_THIRD))));
  }
}
