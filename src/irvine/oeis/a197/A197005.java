package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197005 Decimal expansion of the slope of the line y=mx which meets the curve y=cos(x+Pi/3) orthogonally over the interval [0, 2*Pi] (as in A197004).
 * @author Gregory Morse
 */
public class A197005 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197005() {
    super(1, A197002.abscissa(CR.PI.divide(3)).add(CR.PI.divide(3)).sin().inverse());
  }
}
