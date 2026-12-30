package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197007 Decimal expansion of the slope of the line y=mx which meets the curve y=cos(x+Pi/6) orthogonally over the interval [0, 2*Pi] (as in A197006).
 * @author Gregory Morse
 */
public class A197007 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197007() {
    super(1, A197002.abscissa(CR.PI.divide(6)).add(CR.PI.divide(6)).sin().inverse());
  }
}
