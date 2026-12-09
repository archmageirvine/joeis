package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260536 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00010001.
 * 00000011 or 00010001.
 * @author Gregory Morse
 */
public class A260536 extends LambdaSequence {

  /** Construct the sequence. */
  public A260536() {
    super(1, new PerimeterPatternGrid("00000001", "00000011", "00010001")::square);
  }
}
