package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197011 Decimal expansion of the slope of the line y=mx which meets the curve y=cos(x+1/2) orthogonally over the interval [0, 2*Pi] (as in A197010).
 * @author Gregory Morse
 */
public class A197011 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197011() {
    super(1, A197002.abscissa(CR.HALF).add(CR.HALF).sin().inverse());
  }
}
