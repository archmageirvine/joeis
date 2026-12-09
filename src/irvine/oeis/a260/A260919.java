package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260919 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00010101 00101011 or 01010101.
 * 00101011 or 01010101.
 * @author Gregory Morse
 */
public class A260919 extends LambdaSequence {

  /** Construct the sequence. */
  public A260919() {
    super(1, new PerimeterPatternGrid("00010101", "00101011", "01010101")::square);
  }
}
