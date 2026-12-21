package irvine.oeis.a334;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A334961 Decimal expansion of the distance between neighboring points of intersection of y = sin x and y = cos x.
 * @author Gregory Morse
 */
public class A334961 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A334961() {
    super(1, CR.PI.square().add(2).sqrt());
  }
}
