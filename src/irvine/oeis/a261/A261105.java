package irvine.oeis.a261;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A261105 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00010001 00010101 or 01010101.
 * 00010101 or 01010101.
 * @author Gregory Morse
 */
public class A261105 extends LambdaSequence {

  /** Construct the sequence. */
  public A261105() {
    super(1, new PerimeterPatternGrid("00010001", "00010101", "01010101")::square);
  }
}
