package irvine.oeis.a348;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A348294 Decimal expansion of y-coordinate of the intersection of y = sin(x) and y = arctan(x) in the first quadrant.
 * @author Gregory Morse
 */
public class A348294 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A348294() {
    super(0, new A348293().getCR().sin());
  }
}
