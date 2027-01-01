package irvine.oeis.a104;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A104780 Decimal expansion of solution to sin(x)-exp(-x)=0 around Pi.
 * @author Gregory Morse
 */
public class A104780 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A104780() {
    super(1, CR.THREE, CR.valueOf(3.25),
      x -> x.sin().subtract(x.negate().exp()));
  }
}
