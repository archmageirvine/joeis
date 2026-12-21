package irvine.oeis.a197;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197001 Decimal expansion of the slope of the line y=mx which meets the curve y=1+cos(x) orthogonally over the interval [0, 2*Pi] (as in A197000).
 * @author Gregory Morse
 */
public class A197001 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197001() {
    super(1, A197000.abscissa().sin().inverse());
  }
}
