package irvine.oeis.a335;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A335996 Decimal expansion of the number u such that the arclength on y = x^2 from (0,0) to (u, u^2) is 1.
 * @author Gregory Morse
 */
public class A335996 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A335996() {
    super(0, CR.valueOf(0.5), CR.ONE,
      x -> x.multiply(x.square().multiply(4).add(1).sqrt()).multiply(2)
        .add(x.multiply(2).add(x.square().multiply(4).add(1).sqrt()).log()).subtract(4));
  }
}
