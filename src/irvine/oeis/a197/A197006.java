package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197006 Decimal expansion of xo, where P=(xo,yo) is the point nearest O=(0,0) in which a line y=mx meets the curve y=cos(x+Pi/6) orthogonally.
 * @author Gregory Morse
 */
public class A197006 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197006() {
    super(0, A197002.abscissa(CR.PI.divide(6)));
  }
}
