package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260362 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00001111.
 * 00000011 or 00001111.
 * @author Gregory Morse
 */
public class A260362 extends LambdaSequence {

  /** Construct the sequence. */
  public A260362() {
    super(1, new PerimeterPatternGrid("00000001", "00000011", "00001111")::square);
  }
}
