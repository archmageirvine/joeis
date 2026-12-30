package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197010 Decimal expansion of xo, where P=(xo,yo) is the point nearest O=(0,0) in which a line y=mx meets the curve y=cos(x+1/2) orthogonally.
 * @author Gregory Morse
 */
public class A197010 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197010() {
    super(0, A197002.abscissa(CR.HALF));
  }
}
