package irvine.oeis.a172;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A172084 Decimal expansion of the constant x that satisfies Arithmetic-Geometric-Mean(3,x) = Pi.
 * @author Gregory Morse
 */
public class A172084 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A172084() {
    super(1, CR.THREE, CR.FOUR,
      x -> CR.THREE.agm(x).subtract(CR.PI));
  }
}
