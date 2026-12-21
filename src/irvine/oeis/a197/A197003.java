package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197003 Decimal expansion of the slope of the line y=mx which meets the curve y=cos(x+Pi/4) orthogonally over the interval [0, 2*Pi] (as in A197002).
 * @author Gregory Morse
 */
public class A197003 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197003() {
    super(1, A197002.abscissa(CR.PI.divide(4)).add(CR.PI.divide(4)).sin().inverse());
  }
}
